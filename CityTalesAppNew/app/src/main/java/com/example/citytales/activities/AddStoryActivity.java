package com.example.citytales.activities;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
import com.example.citytales.R;
import com.example.citytales.network.ApiClient;
import com.example.citytales.network.ApiService;
import com.example.citytales.preferences.TokenManager;
import com.example.citytales.utils.CountingRequestBody;
import com.example.citytales.utils.ImageCompressor;
import com.google.android.gms.location.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;


import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddStoryActivity extends AppCompatActivity {

    private static final int PICK_IMAGE = 1001;
    private static final int REQUEST_LOCATION_PERMISSION = 2001;
    private static final int REQUEST_PICK_LOCATION = 3001;

    private ImageView imgPreview;
    private Uri imageUri;
    private ApiService apiService;

    private EditText etTitle, etDesc, etLat, etLng, etEmotion;
    private Button btnPick, btnUpload, btnUseMyLoc, btnPickOnMap;
    private ProgressBar uploadProgress;

    private String jwtToken;
    private FusedLocationProviderClient fusedLocationClient;
    private File compressedFile;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_story);

        apiService = ApiClient.getApiService();
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        etTitle = findViewById(R.id.etTitle);
        etDesc = findViewById(R.id.etDesc);
        etLat = findViewById(R.id.etLat);
        etLng = findViewById(R.id.etLng);
        etEmotion = findViewById(R.id.etEmotion);
        imgPreview = findViewById(R.id.imgPreview);

        btnPick = findViewById(R.id.btnPick);
        btnUpload = findViewById(R.id.btnUpload);
        btnUseMyLoc = findViewById(R.id.btnUseMyLocation);
        btnPickOnMap = findViewById(R.id.btnPickOnMap);
        uploadProgress = findViewById(R.id.uploadProgress);

        String rawToken = TokenManager.getToken(this);
        if (rawToken != null && !rawToken.isEmpty()) {
            jwtToken = "Bearer " + rawToken;
        }

        btnPick.setOnClickListener(v -> pickImage());
        btnUpload.setOnClickListener(v -> uploadStory());
        btnUseMyLoc.setOnClickListener(v -> useMyLocation());
        btnPickOnMap.setOnClickListener(v -> pickLocationOnMap());
    }

    private void pickImage() {
        Intent i = new Intent(Intent.ACTION_PICK);
        i.setType("image/*");
        startActivityForResult(i, PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == Activity.RESULT_OK && data != null) {
            imageUri = data.getData();
            Glide.with(this).load(imageUri).into(imgPreview);
        }

        else if (requestCode == REQUEST_PICK_LOCATION && resultCode == Activity.RESULT_OK && data != null) {
            double lat = data.getDoubleExtra("picked_lat", 0.0);
            double lng = data.getDoubleExtra("picked_lng", 0.0);

            etLat.setText(String.valueOf(lat));
            etLng.setText(String.valueOf(lng));
            Toast.makeText(this, "Location Selected", Toast.LENGTH_SHORT).show();
        }
    }

    // 🔥 Your original code — unchanged
    private File copyUriToFile(Uri uri) throws IOException {
        String fileName = "upload_" + System.currentTimeMillis();
        String ext = ".jpg";

        try (Cursor cursor = getContentResolver().query(uri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                int idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                if (idx >= 0) {
                    String realName = cursor.getString(idx);
                    if (realName != null && realName.contains(".")) {
                        ext = realName.substring(realName.lastIndexOf('.'));
                    }
                }
            }
        }

        File temp = new File(getCacheDir(), fileName + ext);
        InputStream in = getContentResolver().openInputStream(uri);
        OutputStream out = new FileOutputStream(temp);

        byte[] buf = new byte[8192];
        int len;
        while ((len = in.read(buf)) > 0) out.write(buf, 0, len);

        out.close();
        in.close();
        return temp;
    }

    // ✔ Auto GPS location
    private void useMyLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION_PERMISSION);

            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(loc -> {
                    if (loc != null) {
                        etLat.setText(String.valueOf(loc.getLatitude()));
                        etLng.setText(String.valueOf(loc.getLongitude()));
                        Toast.makeText(this, "Location Filled", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Location error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }

    // ✔ Pick location from map
    private void pickLocationOnMap() {
        Intent i = new Intent(this, MapActivity.class);
        i.putExtra("pick_mode", true);
        startActivityForResult(i, REQUEST_PICK_LOCATION);
    }

    private void uploadStory() {
        String title = etTitle.getText().toString().trim();
        String desc = etDesc.getText().toString().trim();
        String lat = etLat.getText().toString().trim();
        String lng = etLng.getText().toString().trim();
        String emotion = etEmotion.getText().toString().trim();

        if (title.isEmpty() || desc.isEmpty() || lat.isEmpty() || lng.isEmpty()) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        uploadProgress.setVisibility(View.VISIBLE);
        btnUpload.setEnabled(false);

        MultipartBody.Part mediaPart = null;
        if (imageUri != null) {
            try {
//                File file = copyUriToFile(imageUri);
//                RequestBody reqFile = RequestBody.create(
//                        file,
//                        MediaType.parse(getContentResolver().getType(imageUri))
//                );
//                mediaPart = MultipartBody.Part.createFormData("media", file.getName(), reqFile);
                File originalFile = copyUriToFile(imageUri);

// Compress image
                compressedFile = ImageCompressor.compress(
                        this,
                        originalFile,
                        1280,   // max width
                        80      // jpg quality
                );

// Counting request body for showing upload progress
                RequestBody fileReq = RequestBody.create(
                        compressedFile,
                        MediaType.parse(getContentResolver().getType(imageUri))
                );

                CountingRequestBody countingBody = new CountingRequestBody(fileReq, (bytesWritten, contentLength) -> {
                    int progress = (int) ((100 * bytesWritten) / contentLength);
                    runOnUiThread(() -> uploadProgress.setProgress(progress));
                });

                mediaPart = MultipartBody.Part.createFormData(
                        "media",
                        compressedFile.getName(),
                        countingBody
                );

            } catch (Exception e) {
                uploadProgress.setVisibility(View.GONE);
                btnUpload.setEnabled(true);
                Toast.makeText(this, "File error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                return;
            }
        }

        RequestBody rTitle = RequestBody.create(title, MediaType.parse("text/plain"));
        RequestBody rDesc = RequestBody.create(desc, MediaType.parse("text/plain"));
        RequestBody rLat = RequestBody.create(lat, MediaType.parse("text/plain"));
        RequestBody rLng = RequestBody.create(lng, MediaType.parse("text/plain"));
        RequestBody rEmotion = RequestBody.create(emotion, MediaType.parse("text/plain"));

        apiService.uploadStory(jwtToken, rTitle, rDesc, rLat, rLng, rEmotion, mediaPart)
                .enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                        uploadProgress.setVisibility(View.GONE);
                        btnUpload.setEnabled(true);

                        if (!response.isSuccessful()) {
                            Toast.makeText(AddStoryActivity.this, "Upload failed", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        Toast.makeText(AddStoryActivity.this, "Uploaded Successfully!", Toast.LENGTH_SHORT).show();

                        Intent i = new Intent(AddStoryActivity.this, MapActivity.class);
                        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(i);
                        finish();
                    }

                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        uploadProgress.setVisibility(View.GONE);
                        btnUpload.setEnabled(true);
                        Toast.makeText(AddStoryActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {

        if (requestCode == REQUEST_LOCATION_PERMISSION &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            useMyLocation();
        } else {
            Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
        }

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }


}