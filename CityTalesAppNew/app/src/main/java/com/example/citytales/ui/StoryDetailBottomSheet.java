//package com.example.citytales.ui;
//
//import android.app.Dialog;
//import android.graphics.Color;
//import android.os.Bundle;
//import android.view.*;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import com.bumptech.glide.Glide;
//import com.example.citytales.R;
//import com.example.citytales.models.Story;
//import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
//
//public class StoryDetailBottomSheet extends BottomSheetDialogFragment {
//
//    private static final String ARG_TITLE = "title";
//    private static final String ARG_DESC = "desc";
//    private static final String ARG_IMAGE = "image";
//    private static final String ARG_EMOTION = "emotion";
//
//    private int getEmotionColor(String emotion) {
//        if (emotion == null) return Color.WHITE;
//
//        switch (emotion.toLowerCase()) {
//            case "happy":
//                return Color.parseColor("#6FCF97"); // soft green
//            case "peaceful":
//                return Color.parseColor("#8AB4F8"); // calm blue
//            case "sad":
//                return Color.parseColor("#9B8BC9"); // muted purple
//            case "angry":
//                return Color.parseColor("#E57373"); // muted red
//            case "nostalgic":
//                return Color.parseColor("#F2C94C"); // warm amber
//            default:
//                return Color.parseColor("#CCCCCC"); // neutral
//        }
//    }
//
//
//    public static StoryDetailBottomSheet newInstance(Story story) {
//        StoryDetailBottomSheet sheet = new StoryDetailBottomSheet();
//        Bundle b = new Bundle();
//        b.putString(ARG_TITLE, story.getTitle());
//        b.putString(ARG_DESC, story.getDescription());
//        b.putString(ARG_EMOTION, story.getEmotionTag());
//
//        if (story.getMedia() != null) {
//            b.putString(ARG_IMAGE, story.getMedia().getUrl());
//        }
//
//        sheet.setArguments(b);
//        return sheet;
//    }
//
//    @Override
//    public Dialog onCreateDialog(Bundle savedInstanceState) {
//        return super.onCreateDialog(savedInstanceState);
//    }
//
//    @Override
//    public View onCreateView(LayoutInflater inflater,
//                             ViewGroup parent,
//                             Bundle savedInstanceState) {
//
//        View v = inflater.inflate(R.layout.fragment_story_detail, parent, false);
//
//        TextView tvTitle = v.findViewById(R.id.storyTitle);
//        TextView tvDesc = v.findViewById(R.id.storyDesc);
//        TextView tvEmotion = v.findViewById(R.id.storyEmotion);
//        ImageView imgStory = v.findViewById(R.id.storyImage);
//
//        if (getArguments() != null) {
//            tvTitle.setText(getArguments().getString(ARG_TITLE));
//            tvDesc.setText(getArguments().getString(ARG_DESC));
//            //tvEmotion.setText(getArguments().getString(ARG_EMOTION));
//            String emotion = story.getEmotionTag();
//            txtEmotion.setText(emotion);
//            txtEmotion.setTextColor(getEmotionColor(emotion));
//
//
//
//
//
//            String img = getArguments().getString(ARG_IMAGE);
//            if (img != null) {
//                Glide.with(this).load(img).into(imgStory);
//            }
//        }
//
//        return v;
//    }
//
//
//}

package com.example.citytales.ui;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.*;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.example.citytales.R;
import com.example.citytales.models.Story;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class StoryDetailBottomSheet extends BottomSheetDialogFragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_DESC = "desc";
    private static final String ARG_IMAGE = "image";
    private static final String ARG_EMOTION = "emotion";

    // 🎨 Emotion → color mapping
    private int getEmotionColor(String emotion) {
        if (emotion == null) return Color.WHITE;

        switch (emotion.toLowerCase()) {
            case "happy":
                return Color.parseColor("#6FCF97"); // soft green
            case "peaceful":
                return Color.parseColor("#8AB4F8"); // calm blue
            case "sad":
                return Color.parseColor("#9B8BC9"); // muted purple
            case "angry":
                return Color.parseColor("#E57373"); // muted red
            case "nostalgic":
                return Color.parseColor("#F2C94C"); // warm amber
            default:
                return Color.parseColor("#CCCCCC"); // neutral
        }
    }

    // ✅ This part is already correct
    public static StoryDetailBottomSheet newInstance(Story story) {
        StoryDetailBottomSheet sheet = new StoryDetailBottomSheet();
        Bundle b = new Bundle();
        b.putString(ARG_TITLE, story.getTitle());
        b.putString(ARG_DESC, story.getDescription());
        b.putString(ARG_EMOTION, story.getEmotionTag());

        if (story.getMedia() != null) {
            b.putString(ARG_IMAGE, story.getMedia().getUrl());
        }

        sheet.setArguments(b);
        return sheet;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return super.onCreateDialog(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup parent,
                             @Nullable Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_story_detail, parent, false);

        TextView tvTitle = v.findViewById(R.id.storyTitle);
        TextView tvDesc = v.findViewById(R.id.storyDesc);
        TextView tvEmotion = v.findViewById(R.id.storyEmotion);
        ImageView imgStory = v.findViewById(R.id.storyImage);

        if (getArguments() != null) {

            tvTitle.setText(getArguments().getString(ARG_TITLE));
            tvDesc.setText(getArguments().getString(ARG_DESC));

            // ✅ Correct emotion handling
            String emotion = getArguments().getString(ARG_EMOTION);
            tvEmotion.setText(emotion);
            tvEmotion.setTextColor(getEmotionColor(emotion));
            tvEmotion.setAlpha(0.95f);


            String img = getArguments().getString(ARG_IMAGE);
            if (img != null && !img.isEmpty()) {
                Glide.with(this)
                        .load(img)
                        .placeholder(R.drawable.img_placeholder)
                        .into(imgStory);
            }
        }

        return v;
    }
}
