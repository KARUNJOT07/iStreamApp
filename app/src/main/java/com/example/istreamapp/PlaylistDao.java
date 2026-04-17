package com.example.istreamapp; // <-- use YOUR package name

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface PlaylistDao {

    @Insert
    void insert(PlaylistItem item);

    @Query("SELECT * FROM playlist WHERE username = :username")
    List<PlaylistItem> getPlaylistForUser(String username);
}