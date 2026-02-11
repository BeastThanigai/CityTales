package com.example.citytales.adapters;

////package com.example.citytales.adapters;
////
////import android.content.Context;
////import android.view.*;
////import android.widget.ImageView;
////import android.widget.TextView;
////
////import androidx.annotation.NonNull;
////import androidx.recyclerview.widget.RecyclerView;
////
////import com.bumptech.glide.Glide;
////import com.example.citytales.R;
////import com.example.citytales.models.Story;
////
////import java.util.List;
////
////public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryHolder> {
////
////    private List<Story> list;
////    private Context context;
////    private OnStoryClick listener;
////
////    public interface OnStoryClick {
////        void onClick(Story story);
////    }
////
////    public StoryAdapter(Context context, List<Story> list, OnStoryClick listener) {
////        this.context = context;
////        this.list = list;
////        this.listener = listener;
////    }
////
////    @NonNull
////    @Override
////    public StoryHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
////        View v = LayoutInflater.from(context).inflate(R.layout.item_story, parent, false);
////        return new StoryHolder(v);
////    }
////
////    @Override
////    public void onBindViewHolder(@NonNull StoryHolder h, int position) {
////        Story s = list.get(position);
////
////        h.title.setText(s.getTitle());
////        h.emotion.setText(s.getEmotionTag());
////
////        if (s.getMedia() != null) {
////            Glide.with(context).load(s.getMedia().getUrl()).into(h.image);
////        }
////
////        h.itemView.setOnClickListener(v -> listener.onClick(s));
////    }
////
////    @Override
////    public int getItemCount() {
////        return list.size();
////    }
////
////    static class StoryHolder extends RecyclerView.ViewHolder {
////
////        ImageView image;
////        TextView title, emotion;
////
////        StoryHolder(View v) {
////            super(v);
////            image = v.findViewById(R.id.itemImage);
////            title = v.findViewById(R.id.itemTitle);
////            emotion = v.findViewById(R.id.itemEmotion);
////        }
////    }
////}
//
//package com.example.citytales.adapters;
//
//import android.content.Context;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//import com.bumptech.glide.Glide;
//import com.example.citytales.R;
//import com.example.citytales.models.Story;
//
//import java.text.SimpleDateFormat;
//import java.util.List;
//import java.util.Locale;
//
//public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryVH> {
//
//    Context context;
//    List<Story> list;
//    StoryClickListener listener;
//
//    public interface StoryClickListener {
//        void onStoryClick(Story s);
//    }
//
//    public StoryAdapter(Context ctx, List<Story> list, StoryClickListener listener) {
//        this.context = ctx;
//        this.list = list;
//        this.listener = listener;
//    }
//
//    @NonNull
//    @Override
//    public StoryVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View v = LayoutInflater.from(context)
//                .inflate(R.layout.story_feed_item, parent, false);
//        return new StoryVH(v);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull StoryVH h, int pos) {
//        Story s = list.get(pos);
//
//        h.txtTitle.setText(s.getTitle());
//        h.txtEmotion.setText(s.getEmotionTag());
//
//        // 💥 FIX: Safe date parsing
//        try {
//            String iso = s.getCreatedAt();   // ISO timestamp from MongoDB (String)
//
//            if (iso != null) {
//                SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
//                isoFormat.setLenient(false);
//                java.util.Date date = isoFormat.parse(iso);
//
//                SimpleDateFormat display = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
//                h.txtDate.setText(display.format(date));
//            } else {
//                h.txtDate.setText("Unknown date");
//            }
//        } catch (Exception e) {
//            h.txtDate.setText("Unknown date");
//        }
//
//        // Thumbnail
//        if (s.getMedia() != null && s.getMedia().getUrl() != null) {
//            Glide.with(context).load(s.getMedia().getUrl()).into(h.imgThumb);
//        } else {
//            h.imgThumb.setImageResource(R.drawable.beast);
//        }
//
//        h.itemView.setOnClickListener(v -> listener.onStoryClick(s));
//    }
//
//
//    @Override
//    public int getItemCount() {
//        return list.size();
//    }
//
//    static class StoryVH extends RecyclerView.ViewHolder {
//
//        ImageView imgThumb;
//        TextView txtTitle, txtEmotion, txtDate;
//
//        public StoryVH(@NonNull View v) {
//            super(v);
//            imgThumb = v.findViewById(R.id.imgThumb);
//            txtTitle = v.findViewById(R.id.txtTitle);
//            txtEmotion = v.findViewById(R.id.txtEmotion);
//            txtDate = v.findViewById(R.id.txtDate);
//        }
//    }
//}


//import android.content.Context;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.GridLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.bumptech.glide.Glide;
//import com.example.citytales.R;
//import com.example.citytales.models.Story;
//
//import java.text.SimpleDateFormat;
//import java.util.List;
//import java.util.Locale;
//
//public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryVH> {
//
//    private final Context context;
//    private List<Story> list;
//    private final StoryClickListener listener;
//
//    private static final int VIEW_TYPE_LIST = 0;
//    private static final int VIEW_TYPE_GRID = 1;
//
//    public interface StoryClickListener {
//        void onStoryClick(Story s);
//    }
//
//    public StoryAdapter(Context ctx, List<Story> list, StoryClickListener listener) {
//        this.context = ctx;
//        this.list = list;
//        this.listener = listener;
//    }
//
//    @Override
//    public int getItemViewType(int position) {
//        // If RecyclerView is set to GridLayoutManager → use GRID layout
//        if (getRecyclerLayoutManager() instanceof GridLayoutManager) {
//            return VIEW_TYPE_GRID;
//        }
//        return VIEW_TYPE_LIST;
//    }
//
//    private RecyclerView.LayoutManager getRecyclerLayoutManager() {
//        try {
//            // Parent RecyclerView is set when adapter attaches
//            return parentRecycler != null ? parentRecycler.getLayoutManager() : null;
//        } catch (Exception e) {
//            return null;
//        }
//    }
//
//    private RecyclerView parentRecycler;
//
//    @Override
//    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
//        this.parentRecycler = recyclerView;
//        super.onAttachedToRecyclerView(recyclerView);
//    }
//
//    @NonNull
//    @Override
//    public StoryVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//
//        View v;
//
//        // 👇 auto-select layout based on current mode
//        if (viewType == VIEW_TYPE_GRID) {
//            v = LayoutInflater.from(context).inflate(R.layout.item_story_grid, parent, false);
//        } else {
//            v = LayoutInflater.from(context).inflate(R.layout.story_feed_item, parent, false);
//        }
//
//        return new StoryVH(v, viewType);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull StoryVH h, int pos) {
//
//        Story s = list.get(pos);
//
//        // Common bindings
//        h.txtTitle.setText(s.getTitle());
//        h.txtEmotion.setText(s.getEmotionTag());
//
//        // Date parsing (unchanged — your logic)
//        try {
//            String iso = s.getCreatedAt();
//            if (iso != null) {
//                SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
//                java.util.Date date = isoFormat.parse(iso);
//                SimpleDateFormat display = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
//                h.txtDate.setText(display.format(date));
//            } else {
//                h.txtDate.setText("Unknown date");
//            }
//        } catch (Exception e) {
//            h.txtDate.setText("Unknown date");
//        }
//
//        // Thumbnail loading
//        if (s.getMedia() != null && s.getMedia().getUrl() != null) {
//            Glide.with(context)
//                    .load(s.getMedia().getUrl())
//                    .placeholder(R.drawable.placeholder_image)
//                    .centerCrop()
//                    .into(h.imgThumb);
//        } else {
//            h.imgThumb.setImageResource(R.drawable.placeholder_image);
//        }
//
//        // Click
//        h.itemView.setOnClickListener(v -> listener.onStoryClick(s));
//    }
//
//    @Override
//    public int getItemCount() {
//        return list.size();
//    }
//
//    // Swap new data after filtering
//    public void updateData(List<Story> newList) {
//        this.list = newList;
//        notifyDataSetChanged();
//    }
//
//    static class StoryVH extends RecyclerView.ViewHolder {
//
//        ImageView imgThumb;
//        TextView txtTitle, txtEmotion, txtDate;
//
//        public StoryVH(@NonNull View v, int type) {
//            super(v);
//
//            // Both layouts share SAME ids!
//            imgThumb = v.findViewById(R.id.imgThumb);
//            txtTitle = v.findViewById(R.id.txtTitle);
//            txtEmotion = v.findViewById(R.id.txtEmotion);
//            txtDate = v.findViewById(R.id.txtDate);
//
//            // For GRID layout, txtDate may not exist — safe fallback
//            if (type == VIEW_TYPE_GRID && txtDate == null) {
//                txtDate = new TextView(v.getContext());
//            }
//        }
//    }
//}



import android.content.Context;
import android.view.*;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.citytales.R;
import com.example.citytales.models.Story;

import java.util.List;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryVH> {

    private Context context;
    private List<Story> stories;
    private StoryClickListener listener = null;


    // ✅ OLD WORKING CONSTRUCTOR (KEEP)
    public StoryAdapter(Context context, List<Story> stories) {
        this.context = context;
        this.stories = stories;
    }

    // ✅ NEW CONSTRUCTOR (Profile only)
    public StoryAdapter(Context context, List<Story> stories, StoryClickListener listener) {
        this.context = context;
        this.stories = stories;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StoryVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_story, parent, false);
        return new StoryVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull StoryVH holder, int position) {
        Story story = stories.get(position);

        if (holder.txtTitle != null) {
            holder.txtTitle.setText(story.getTitle());
        }

        if (holder.txtEmotion != null) {
            holder.txtEmotion.setText(story.getEmotionTag());
        }


        if (holder.img != null) {
            if (story.getMedia() != null && story.getMedia().getUrl() != null) {
                Glide.with(context)
                        .load(story.getMedia().getUrl())
                        .placeholder(R.drawable.img_placeholder)
                        .into(holder.img);
            } else {
                holder.img.setImageResource(R.drawable.img_placeholder);
            }
        }


        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onStoryClick(story);
            }
        });


        // ✅ Profile-only menu
        if (listener != null && holder.btnMore != null) {
            holder.btnMore.setVisibility(View.VISIBLE);
            holder.btnMore.setOnClickListener(v -> showMenu(v, story));
        } else if (holder.btnMore != null) {
            holder.btnMore.setVisibility(View.GONE);
        }

    }

    private void showMenu(View v, Story story) {
        PopupMenu menu = new PopupMenu(context, v);
        menu.inflate(R.menu.menu_story_options);

        menu.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_edit) {
                listener.onEditStory(story);
                return true;
            }
            if (item.getItemId() == R.id.action_delete) {
                listener.onDeleteStory(story);
                return true;
            }
            return false;
        });

        menu.show();
    }

    @Override
    public int getItemCount() {
        return stories == null ? 0 : stories.size();
    }

    static class StoryVH extends RecyclerView.ViewHolder {

        ImageView img, btnMore;
        TextView txtTitle, txtEmotion;

        StoryVH(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.storyImage);
            txtTitle = itemView.findViewById(R.id.storyTitle);
            txtEmotion = itemView.findViewById(R.id.storyEmotion);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }

    // 🔗 Listener
    public interface StoryClickListener {
        void onStoryClick(Story story);
        void onEditStory(Story story);
        void onDeleteStory(Story story);
    }
}
