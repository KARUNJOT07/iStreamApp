package com.example.istreamapp; // <-- use YOUR package name

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PlaylistFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_playlist, container, false);

        RecyclerView recycler = view.findViewById(R.id.playlist_recycler);

        SharedPreferences prefs = requireContext().getSharedPreferences("session", 0);
        String currentUser = prefs.getString("username", "");

        List<PlaylistItem> items = AppDatabase.getInstance(getContext())
                .playlistDao().getPlaylistForUser(currentUser);

        if (items.isEmpty()) {
            Toast.makeText(getContext(), "Your playlist is empty", Toast.LENGTH_SHORT).show();
        }

        PlaylistAdapter adapter = new PlaylistAdapter(items, item -> {
            // When clicked, go to home and play this URL
            HomeFragment home = new HomeFragment();
            Bundle args = new Bundle();
            args.putString("url", item.getVideoUrl());
            home.setArguments(args);

            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, home)
                    .commit();
        });

        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        recycler.setAdapter(adapter);

        return view;
    }
}