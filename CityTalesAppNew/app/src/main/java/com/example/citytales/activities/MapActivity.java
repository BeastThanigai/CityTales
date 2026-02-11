//package com.example.citytales.activities;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.util.Log;
//import android.widget.Toast;
//
//import androidx.fragment.app.FragmentActivity;
//
//import com.example.citytales.R;
//import com.example.citytales.models.Story;
//import com.example.citytales.network.ApiClient;
//import com.example.citytales.network.ApiResponse;
//import com.example.citytales.network.ApiService;
//import com.example.citytales.ui.StoryDetailBottomSheet;
//import com.google.android.gms.maps.*;
//import com.google.android.gms.maps.model.*;
//
//import com.google.android.material.floatingactionbutton.FloatingActionButton;
//
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//import java.util.List;
//
//public class MapActivity extends FragmentActivity implements OnMapReadyCallback {
//
//    private GoogleMap mMap;
//    private ApiService apiService;
//    private static final String TAG = "MapActivity";
//
//    private boolean pickMode = false; // <-- NEW: used for selecting a map location
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_map);
//
//        apiService = ApiClient.getApiService();
//
//        pickMode = getIntent().getBooleanExtra("pick_mode", false); // <-- NEW
//
//        // Floating button
//        FloatingActionButton fab = findViewById(R.id.fabAdd);
//
//        if (pickMode) {
//            fab.setVisibility(FloatingActionButton.GONE); // hide button in pick-mode
//        } else {
//            fab.setOnClickListener(v ->
//                    startActivity(new Intent(MapActivity.this, AddStoryActivity.class))
//            );
//        }
//
//        FloatingActionButton fabExplore = findViewById(R.id.fabExplore);
//
//        fabExplore.setOnClickListener(v -> {
//            Intent i = new Intent(MapActivity.this, StoryFeedActivity.class);
//            startActivity(i);
//        });
//
//
//        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
//                .findFragmentById(R.id.mapFragment);
//        if (mapFragment != null) mapFragment.getMapAsync(this);
//    }
//
//    @Override
//    public void onMapReady(GoogleMap googleMap) {
//        this.mMap = googleMap;
//        mMap.getUiSettings().setZoomControlsEnabled(true);
//
//        if (pickMode) {
//            enablePickMode();
//        } else {
//            loadStoriesAndPlot();
//        }
//    }
//
//    // 🔥 NEW: Pick location mode for AddStoryActivity
//    private void enablePickMode() {
//
//        mMap.setOnMapClickListener(latLng -> {
//            Intent result = new Intent();
//            result.putExtra("picked_lat", latLng.latitude);
//            result.putExtra("picked_lng", latLng.longitude);
//
//            setResult(RESULT_OK, result);
//            finish();
//        });
//
//        // Default camera start position
//        LatLng chennai = new LatLng(13.0827, 80.2707);
//        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(chennai, 12f));
//
//        Toast.makeText(this, "Tap on the map to pick location", Toast.LENGTH_LONG).show();
//    }
//
//    private void loadStoriesAndPlot() {
//
//        apiService.getStories(null, null, null, null)
//                .enqueue(new Callback<ApiResponse<List<Story>>>() {
//                    @Override
//                    public void onResponse(Call<ApiResponse<List<Story>>> call,
//                                           Response<ApiResponse<List<Story>>> response) {
//
//                        if (!response.isSuccessful() || response.body() == null) {
//                            Toast.makeText(MapActivity.this,
//                                    "Failed to fetch stories", Toast.LENGTH_SHORT).show();
//                            return;
//                        }
//
//                        List<Story> stories = response.body().getData();
//                        if (stories == null || stories.isEmpty()) {
//                            Toast.makeText(MapActivity.this, "No stories found", Toast.LENGTH_SHORT).show();
//                            return;
//                        }
//
//                        // Clear old markers
//                        mMap.clear();
//
//                        for (Story s : stories) {
//                            LatLng pos = new LatLng(s.getLocation().getLat(), s.getLocation().getLng());
//
//                            MarkerOptions markerOptions = new MarkerOptions()
//                                    .position(pos)
//                                    .title(s.getTitle())
//                                    .icon(getMarkerIconForEmotion(s.getEmotionTag()));
//
//                            Marker marker = mMap.addMarker(markerOptions);
//                            marker.setTag(s);
//                        }
//
//                        // Marker click → open bottom sheet
//                        mMap.setOnMarkerClickListener(marker -> {
//                            Story story = (Story) marker.getTag();
//                            if (story != null && !isFinishing()) {
//                                StoryDetailBottomSheet sheet = StoryDetailBottomSheet.newInstance(story);
//                                sheet.show(getSupportFragmentManager(), "storyDetail");
//                            }
//                            return true;
//                        });
//
//                        // Focus on first story
//                        Story first = stories.get(0);
//                        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(
//                                new LatLng(first.getLocation().getLat(), first.getLocation().getLng()), 12f
//                        ));
//                    }
//
//                    @Override
//                    public void onFailure(Call<ApiResponse<List<Story>>> call, Throwable t) {
//                        Toast.makeText(MapActivity.this,
//                                "Network Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
//                        Log.e(TAG, "getStories failure", t);
//                    }
//                });
//    }
//
//    private BitmapDescriptor getMarkerIconForEmotion(String emotion) {
//        float hue = BitmapDescriptorFactory.HUE_AZURE;
//        if (emotion == null) return BitmapDescriptorFactory.defaultMarker(hue);
//
//        switch (emotion.toLowerCase()) {
//            case "nostalgic": hue = BitmapDescriptorFactory.HUE_BLUE; break;
//            case "happy": hue = BitmapDescriptorFactory.HUE_YELLOW; break;
//            case "romantic": hue = BitmapDescriptorFactory.HUE_ROSE; break;
//            case "scary": hue = BitmapDescriptorFactory.HUE_RED; break;
//            case "peaceful": hue = BitmapDescriptorFactory.HUE_GREEN; break;
//        }
//        return BitmapDescriptorFactory.defaultMarker(hue);
//    }
//
//    @Override
//    protected void onResume() {
//        super.onResume();
//        if (!pickMode && mMap != null) {
//            loadStoriesAndPlot(); // refresh markers after uploading
//        }
//    }
//}

package com.example.citytales.activities;

import android.content.Intent;
import android.graphics.*;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.fragment.app.FragmentActivity;

import com.example.citytales.R;
import com.example.citytales.models.Story;
import com.example.citytales.network.ApiClient;
import com.example.citytales.network.ApiResponse;
import com.example.citytales.network.ApiService;
import com.example.citytales.ui.StoryDetailBottomSheet;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.List;

public class MapActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ApiService apiService;
    private static final String TAG = "MapActivity";

    private boolean pickMode = false; // used for selecting a map location

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        apiService = ApiClient.getApiService();

        pickMode = getIntent().getBooleanExtra("pick_mode", false); // pick mode

        // Floating button
        FloatingActionButton fab = findViewById(R.id.fabAdd);

        if (pickMode) {
            fab.setVisibility(FloatingActionButton.GONE); // hide button in pick-mode
        } else {
            fab.setOnClickListener(v ->
                    startActivity(new Intent(MapActivity.this, AddStoryActivity.class))
            );
        }

        FloatingActionButton fabExplore = findViewById(R.id.fabExplore);
        fabExplore.setOnClickListener(v -> {
            Intent i = new Intent(MapActivity.this, StoryFeedActivity.class);
            startActivity(i);
        });

        FloatingActionButton fabProfile = findViewById(R.id.fabProfile);
        fabProfile.setOnClickListener(v ->{
                Intent intent = new Intent(MapActivity.this, ProfileActivity.class);
        startActivity(intent);
    });


        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.mapFragment);
        if (mapFragment != null) mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        this.mMap = googleMap;
        mMap.getUiSettings().setZoomControlsEnabled(true);

        if (pickMode) {
            enablePickMode();
        } else {
            loadStoriesAndPlot();
        }
    }

    // Pick location mode for AddStoryActivity
    private void enablePickMode() {

        mMap.setOnMapClickListener(latLng -> {
            Intent result = new Intent();
            result.putExtra("picked_lat", latLng.latitude);
            result.putExtra("picked_lng", latLng.longitude);

            setResult(RESULT_OK, result);
            finish();
        });

        // Default camera start position (Chennai)
        LatLng chennai = new LatLng(13.0827, 80.2707);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(chennai, 12f));

        Toast.makeText(this, "Tap on the map to pick location", Toast.LENGTH_LONG).show();
    }

    private void loadStoriesAndPlot() {

        apiService.getStories(null, null, null, null)
                .enqueue(new Callback<ApiResponse<List<Story>>>() {
                    @Override
                    public void onResponse(Call<ApiResponse<List<Story>>> call,
                                           Response<ApiResponse<List<Story>>> response) {

                        if (!response.isSuccessful() || response.body() == null) {
                            Toast.makeText(MapActivity.this,
                                    "Failed to fetch stories", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        List<Story> stories = response.body().getData();
                        if (stories == null || stories.isEmpty()) {
                            Toast.makeText(MapActivity.this, "No stories found", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        // Clear old markers
                        mMap.clear();

                        for (Story s : stories) {
                            if (s == null || s.getLocation() == null) continue;
                            LatLng pos = new LatLng(s.getLocation().getLat(), s.getLocation().getLng());

                            MarkerOptions markerOptions = new MarkerOptions()
                                    .position(pos)
                                    .title(s.getTitle())
                                    .icon(createEmotionMarker(s.getEmotionTag(), s.getTitle()));

                            Marker marker = mMap.addMarker(markerOptions);
                            marker.setTag(s);
                        }

                        // Marker click → open bottom sheet
                        mMap.setOnMarkerClickListener(marker -> {
                            Story story = (Story) marker.getTag();
                            if (story != null && !isFinishing()) {
                                StoryDetailBottomSheet sheet = StoryDetailBottomSheet.newInstance(story);
                                sheet.show(getSupportFragmentManager(), "storyDetail");
                            }
                            return true;
                        });

                        // Focus on first story
                        Story first = stories.get(0);
                        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(
                                new LatLng(first.getLocation().getLat(), first.getLocation().getLng()), 12f
                        ));
                    }

                    @Override
                    public void onFailure(Call<ApiResponse<List<Story>>> call, Throwable t) {
                        Toast.makeText(MapActivity.this,
                                "Network Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
                        Log.e(TAG, "getStories failure", t);
                    }
                });
    }

    /**
     * Create a BitmapDescriptor marker for a given emotion.
     * We generate a colored circular marker with an initial letter.
     */
    private BitmapDescriptor createEmotionMarker(String emotion, String title) {
        int size = 120; // px
        int radius = size / 2;
        int bgColor = getColorForEmotion(emotion);
        String letter = "S";
        if (title != null && title.length() > 0) letter = title.substring(0, 1).toUpperCase();

        Bitmap bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);

        // Draw circle background
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(bgColor);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(radius, radius, radius, paint);

        // Draw inner ring
        Paint ring = new Paint(Paint.ANTI_ALIAS_FLAG);
        ring.setStyle(Paint.Style.STROKE);
        ring.setStrokeWidth(6f);
        ring.setColor(Color.WHITE);
        canvas.drawCircle(radius, radius, radius - 3, ring);

        // Draw letter
        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(44f);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        Rect textBounds = new Rect();
        textPaint.getTextBounds(letter, 0, letter.length(), textBounds);
        float x = radius - textBounds.width() / 2f - textBounds.left;
        float y = radius + textBounds.height() / 2f;
        canvas.drawText(letter, x, y, textPaint);

        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }

    private int getColorForEmotion(String emotion) {
        if (emotion == null) return Color.parseColor("#FFA726"); // orange default
        switch (emotion.toLowerCase()) {
            case "nostalgic": return Color.parseColor("#42A5F5"); // blue
            case "happy": return Color.parseColor("#FFEB3B"); // yellow
            case "romantic": return Color.parseColor("#EC407A"); // pink
            case "scary": return Color.parseColor("#E53935"); // red
            case "peaceful": return Color.parseColor("#66BB6A"); // green
            case "nostalgia": return Color.parseColor("#8D6E63"); // brown
            default: return Color.parseColor("#FFA726");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!pickMode && mMap != null) {
            loadStoriesAndPlot(); // refresh markers after uploading
        }
    }
}
