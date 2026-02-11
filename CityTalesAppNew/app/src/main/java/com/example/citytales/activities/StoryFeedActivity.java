//package com.example.citytales.activities;
//
//import android.os.Bundle;
//import android.widget.Toast;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
//import com.example.citytales.R;
//import com.example.citytales.adapters.StoryAdapter;
//import com.example.citytales.models.Story;
//import com.example.citytales.network.ApiClient;
//import com.example.citytales.network.ApiResponse;
//import com.example.citytales.network.ApiService;
//import com.example.citytales.ui.StoryDetailBottomSheet;
//import androidx.recyclerview.widget.RecyclerView;
//import java.util.ArrayList;
//import java.util.List;
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class StoryFeedActivity extends AppCompatActivity {
//
//    RecyclerView recyclerStories;
//    SwipeRefreshLayout swipeRefresh;
//    StoryAdapter adapter;
//    ApiService apiService;
//
//    List<Story> storyList = new ArrayList<>();
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_story_feed);
//
//        apiService = ApiClient.getApiService();
//
//        recyclerStories = findViewById(R.id.recyclerStories);
//        swipeRefresh = findViewById(R.id.swipeRefresh);
//
//        adapter = new StoryAdapter(this, storyList, story -> {
//            StoryDetailBottomSheet sheet = StoryDetailBottomSheet.newInstance(story);
//            sheet.show(getSupportFragmentManager(), "storyDetail");
//        });
//
//        recyclerStories.setLayoutManager(new LinearLayoutManager(this));
//        recyclerStories.setAdapter(adapter);
//
//        swipeRefresh.setOnRefreshListener(this::loadStories);
//
//        loadStories();
//    }
//
//    private void loadStories() {
//        swipeRefresh.setRefreshing(true);
//
//        apiService.getStories(null, null, null, null)
//                .enqueue(new Callback<ApiResponse<List<Story>>>() {
//                    @Override
//                    public void onResponse(Call<ApiResponse<List<Story>>> call,
//                                           Response<ApiResponse<List<Story>>> response) {
//
//                        swipeRefresh.setRefreshing(false);
//
//                        if (!response.isSuccessful() || response.body() == null) {
//                            Toast.makeText(StoryFeedActivity.this,
//                                    "Failed to load stories", Toast.LENGTH_SHORT).show();
//                            return;
//                        }
//
//                        storyList.clear();
//                        storyList.addAll(response.body().getData());
//                        adapter.notifyDataSetChanged();
//                    }
//
//                    @Override
//                    public void onFailure(Call<ApiResponse<List<Story>>> call, Throwable t) {
//                        swipeRefresh.setRefreshing(false);
//                        Toast.makeText(StoryFeedActivity.this,
//                                "Network error: " + t.getMessage(), Toast.LENGTH_LONG).show();
//                    }
//                });
//    }
//}


package com.example.citytales.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.citytales.R;
import com.example.citytales.adapters.StoryAdapter;
import com.example.citytales.models.Story;
import com.example.citytales.network.ApiClient;
import com.example.citytales.network.ApiResponse;
import com.example.citytales.network.ApiService;
import com.example.citytales.ui.StoryDetailBottomSheet;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class StoryFeedActivity extends AppCompatActivity {

    RecyclerView recyclerStories;
    SwipeRefreshLayout swipeRefresh;
    StoryAdapter adapter;
    ApiService apiService;

    List<Story> storyList = new ArrayList<>();
    List<Story> filteredList = new ArrayList<>();

    ChipGroup chipGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_feed);

        apiService = ApiClient.getApiService();

        recyclerStories = findViewById(R.id.recyclerStories);
        swipeRefresh = findViewById(R.id.swipeRefresh);
        chipGroup = findViewById(R.id.chipGroup);

//        adapter = new StoryAdapter(this, filteredList, story -> {
//            // This opens your StoryDetailBottomSheet (same as before)
//            try {
//                StoryDetailBottomSheet sheet = StoryDetailBottomSheet.newInstance(story);
//                sheet.show(getSupportFragmentManager(), "storyDetail");
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
        adapter = new StoryAdapter(
                this,
                filteredList,
                new StoryAdapter.StoryClickListener() {

                    @Override
                    public void onStoryClick(Story story) {
                        StoryDetailBottomSheet sheet =
                                StoryDetailBottomSheet.newInstance(story);
                        sheet.show(getSupportFragmentManager(), "storyDetail");
                    }

                    @Override
                    public void onEditStory(Story story) {
                        // NOT USED in StoryFeed
                    }

                    @Override
                    public void onDeleteStory(Story story) {
                        // NOT USED in StoryFeed
                    }
                }
        );


        GridLayoutManager glm = new GridLayoutManager(this, 2);
        recyclerStories.setLayoutManager(glm);
        recyclerStories.setAdapter(adapter);

        swipeRefresh.setOnRefreshListener(this::loadStories);

        // Chip selection listener
        chipGroup.setOnCheckedChangeListener((group, checkedId) -> {
            // Map chip id to emotion filter string
            String filter = null;
            if (checkedId == R.id.chip_all) filter = null;
            else if (checkedId == R.id.chip_happy) filter = "happy";
            else if (checkedId == R.id.chip_romantic) filter = "romantic";
            else if (checkedId == R.id.chip_scary) filter = "scary";
            else if (checkedId == R.id.chip_peaceful) filter = "peaceful";
            else if (checkedId == R.id.chip_nostalgic) filter = "nostalgic";

            applyFilter(filter);
        });

        loadStories();
    }

    private void loadStories() {
        swipeRefresh.setRefreshing(true);

        apiService.getStories(null, null, null, null)
                .enqueue(new Callback<ApiResponse<List<Story>>>() {
                    @Override
                    public void onResponse(Call<ApiResponse<List<Story>>> call,
                                           Response<ApiResponse<List<Story>>> response) {

                        swipeRefresh.setRefreshing(false);

                        if (!response.isSuccessful() || response.body() == null) {
                            Toast.makeText(StoryFeedActivity.this,
                                    "Failed to load stories", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        storyList.clear();
                        List<Story> data = response.body().getData();
                        if (data != null) storyList.addAll(data);

                        // default filter: All
                        applyFilter(null);
                    }

                    @Override
                    public void onFailure(Call<ApiResponse<List<Story>>> call, Throwable t) {
                        swipeRefresh.setRefreshing(false);
                        Toast.makeText(StoryFeedActivity.this,
                                "Network error: " + t.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void applyFilter(String emotion) {
        filteredList.clear();
        if (emotion == null || emotion.isEmpty()) {
            filteredList.addAll(storyList);
        } else {
            for (Story s : storyList) {
                if (s == null) continue;
                String e = s.getEmotionTag();
                if (e != null && e.equalsIgnoreCase(emotion)) {
                    filteredList.add(s);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}
