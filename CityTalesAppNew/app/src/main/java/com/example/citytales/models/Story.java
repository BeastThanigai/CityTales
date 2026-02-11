package com.example.citytales.models;

public class Story {

    private String _id;
    private String title;
    private String description;
    private Location location;
    private String emotionTag;
    private boolean isPublic;
    private Media media;
    private User author;
    private String createdAt;

    // --- Inner Location Class ---
    public static class Location {
        private double lat;
        private double lng;

        public double getLat() { return lat; }
        public double getLng() { return lng; }

        public void setLat(double lat) { this.lat = lat; }
        public void setLng(double lng) { this.lng = lng; }
    }

    // --- Inner Media Class ---
    public static class Media {
        private String url;
        private String public_id;
        private String mediaType;

        public String getUrl() { return url; }
        public String getPublicId() { return public_id; }
        public String getMediaType() { return mediaType; }
    }

    // ----------- MAIN STORY GETTERS ----------
    public String getId() { return _id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Location getLocation() { return location; }
    public String getEmotionTag() { return emotionTag; }
    public boolean isPublic() { return isPublic; }
    public Media getMedia() { return media; }
    public User getAuthor() { return author; }
    public String getCreatedAt() { return createdAt; }
}
