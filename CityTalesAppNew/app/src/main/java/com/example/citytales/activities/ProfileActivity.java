package com.example.citytales.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citytales.R;
import com.example.citytales.adapters.StoryAdapter;
import com.example.citytales.models.Story;
import com.example.citytales.ui.StoryDetailBottomSheet;

import com.example.citytales.network.ApiClient;
import com.example.citytales.network.ApiResponse;
import com.example.citytales.network.ApiService;
import com.example.citytales.preferences.TokenManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
//
//public class ProfileActivity extends AppCompatActivity implements StoryAdapter.StoryClickListener
//{
//
//    private RecyclerView rvMyStories;
//    private StoryAdapter adapter;
//
//    @Override
//    protected void onCreate(@Nullable Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_profile);
//
//        rvMyStories = findViewById(R.id.rvMyStories);
//        rvMyStories.setLayoutManager(new LinearLayoutManager(this));
//
//        fetchMyStories();
//    }
//
//    private void fetchMyStories() {
//
//        String token = TokenManager.getToken(this);
//        if (token == null) {
//            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        ApiService apiService = ApiClient.getApiService();
//
//
//        Call<ApiResponse<List<Story>>> call =
//                apiService.getMyStories("Bearer " + token);
//
//        call.enqueue(new Callback<ApiResponse<List<Story>>>() {
//            @Override
//            public void onResponse(Call<ApiResponse<List<Story>>> call,
//                                   Response<ApiResponse<List<Story>>> response) {
//
//                if (response.isSuccessful()
//                        && response.body() != null
//                        && response.body().getData() != null) {
//
//                    List<Story> stories = response.body().getData();
//
//                    adapter = new StoryAdapter(
//                            ProfileActivity.this,
//                            stories,
//                            new StoryAdapter.StoryClickListener() {
//
//                                @Override
//                                public void onStoryClick(Story story) {
//                                    StoryDetailBottomSheet
//                                            .newInstance(story)
//                                            .show(getSupportFragmentManager(), "story_detail");
//                                }
//
//                                @Override
//                                public void onEditClick(Story story) {
//                                    Intent i = new Intent(ProfileActivity.this, AddStoryActivity.class);
//                                    i.putExtra("isEdit", true);
//                                    i.putExtra("storyId", story.getId());
//                                    i.putExtra("title", story.getTitle());
//                                    i.putExtra("desc", story.getDescription());
//                                    i.putExtra("emotion", story.getEmotionTag());
//                                    startActivity(i);
//                                }
//
//                                @Override
//                                public void onDeleteClick(Story story) {
//                                    confirmDelete(story);
//                                }
//                            }
//                    );
//
//                    rvMyStories.setAdapter(adapter);
//
//                } else {
//                    Toast.makeText(ProfileActivity.this,
//                            "No stories found",
//                            Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<ApiResponse<List<Story>>> call, Throwable t) {
//                t.printStackTrace();
//                Toast.makeText(ProfileActivity.this,
//                        "Failed to load stories",
//                        Toast.LENGTH_SHORT).show();
//            }
//
//        });
//    }
//
//    private void confirmDelete(Story story) {
//        new AlertDialog.Builder(this)
//                .setTitle("Delete story?")
//                .setMessage("This cannot be undone.")
//                .setPositiveButton("Delete", (d, w) -> deleteStory(story))
//                .setNegativeButton("Cancel", null)
//                .show();
//    }
//
//    private void deleteStory(Story story) {
//        ApiService api = ApiClient.getApiService();
//        api.deleteStory("Bearer " + token, story.getId())
//                .enqueue(new Callback<Void>() {
//                    @Override
//                    public void onResponse(Call<Void> call, Response<Void> res) {
//                        if (res.isSuccessful()) {
//                            adapter.removeStory(story);
//                            checkEmptyState();
//                        }
//                    }
//
//                    @Override
//                    public void onFailure(Call<Void> call, Throwable t) {
//                        Toast.makeText(ProfileActivity.this,
//                                "Failed to delete", Toast.LENGTH_SHORT).show();
//                    }
//                });
//    }
//
//    private void checkEmptyState() {
//        if (stories == null || stories.isEmpty()) {
//            emptyState.setVisibility(View.VISIBLE);
//            recyclerView.setVisibility(View.GONE);
//        } else {
//            emptyState.setVisibility(View.GONE);
//            recyclerView.setVisibility(View.VISIBLE);
//        }
//    }
//
//
//}

public class ProfileActivity extends AppCompatActivity
        implements StoryAdapter.StoryClickListener {

    RecyclerView rv;
    TextView emptyText;
    Button btnAdd;
    StoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        rv = findViewById(R.id.rvMyStories);
        emptyText = findViewById(R.id.txtEmpty);
        btnAdd = findViewById(R.id.btnAddStory);

        rv.setLayoutManager(new LinearLayoutManager(this));

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddStoryActivity.class)));

        loadMyStories();
    }

    private void loadMyStories() {
        String token = TokenManager.getToken(this);

        ApiService api = ApiClient.getApiService();
        api.getMyStories("Bearer " + token)
                .enqueue(new Callback<ApiResponse<List<Story>>>() {

                    @Override
                    public void onResponse(Call<ApiResponse<List<Story>>> call,
                                           Response<ApiResponse<List<Story>>> res) {

                        if (res.isSuccessful()
                                && res.body() != null
                                && res.body().getData() != null) {

                            List<Story> list = res.body().getData();

                            if (list.isEmpty()) {
                                showEmpty();
                            } else {
                                hideEmpty();
                                adapter = new StoryAdapter(
                                        ProfileActivity.this,
                                        list,
                                        ProfileActivity.this
                                );
                                rv.setAdapter(adapter);
                            }
                        } else {
                            showEmpty();
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse<List<Story>>> call, Throwable t) {
                        showEmpty();
                    }
                });
    }

    private void showEmpty() {
        rv.setVisibility(View.GONE);
        emptyText.setVisibility(View.VISIBLE);
        btnAdd.setVisibility(View.VISIBLE);
    }

    private void hideEmpty() {
        rv.setVisibility(View.VISIBLE);
        emptyText.setVisibility(View.GONE);
        btnAdd.setVisibility(View.GONE);
    }

    // =======================
    // Adapter callbacks
    // =======================

    @Override
    public void onStoryClick(Story story) {
        StoryDetailBottomSheet
                .newInstance(story)
                .show(getSupportFragmentManager(), "story");
    }

    @Override
    public void onEditStory(Story story) {
        Intent i = new Intent(this, AddStoryActivity.class);
        i.putExtra("story_id", story.getId());
        startActivity(i);
    }

    @Override
    public void onDeleteStory(Story story) {
        new AlertDialog.Builder(this)
                .setTitle("Delete story?")
                .setMessage("This cannot be undone.")
                .setPositiveButton("Delete", (d, w) -> deleteStory(story))
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteStory(Story story) {
        ApiClient.getApiService()
                .deleteStory(
                        "Bearer " + TokenManager.getToken(this),
                        story.getId()
                )
                .enqueue(new Callback<ApiResponse<Void>>() {

                    @Override
                    public void onResponse(Call<ApiResponse<Void>> call,
                                           Response<ApiResponse<Void>> response) {
                        if (response.isSuccessful()) {
                            loadMyStories(); // refresh list
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse<Void>> call, Throwable t) {
                        t.printStackTrace();
                    }
                });
    }

}
