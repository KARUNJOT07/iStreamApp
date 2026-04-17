package com.example.istreamapp; // <-- use YOUR package name

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "playlist")
public class PlaylistItem {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String username;
    private String videoUrl;

    public PlaylistItem(String username, String videoUrl) {
        this.username = username;
        this.videoUrl = videoUrl;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
}