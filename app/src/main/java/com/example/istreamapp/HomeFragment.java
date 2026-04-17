package com.example.istreamapp; // <-- use YOUR package name

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    private WebView webView;
    private EditText urlInput;
    private String currentUsername;

    @SuppressLint("SetJavaScriptEnabled")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        urlInput = view.findViewById(R.id.url_input);
        webView = view.findViewById(R.id.webview);
        Button playBtn = view.findViewById(R.id.btn_play);
        Button addBtn = view.findViewById(R.id.btn_add_playlist);
        Button playlistBtn = view.findViewById(R.id.btn_my_playlist);
        Button logoutBtn = view.findViewById(R.id.btn_logout);

        // Set up WebView
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);

        // Get current logged-in user
        SharedPreferences prefs = requireContext().getSharedPreferences("session", 0);
        currentUsername = prefs.getString("username", "");

        // Check if a URL was passed (from playlist screen)
        if (getArguments() != null) {
            String passedUrl = getArguments().getString("url");
            if (passedUrl != null) {
                urlInput.setText(passedUrl);
                playVideo(passedUrl);
            }
        }

        playBtn.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();
            playVideo(url);
        });

        addBtn.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();
            String videoId = extractVideoId(url);
            if (videoId == null) {
                Toast.makeText(getContext(), "Invalid YouTube URL", Toast.LENGTH_SHORT).show();
                return;
            }
            AppDatabase.getInstance(getContext()).playlistDao()
                    .insert(new PlaylistItem(currentUsername, url));
            Toast.makeText(getContext(), "Added to playlist", Toast.LENGTH_SHORT).show();
        });

        playlistBtn.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new PlaylistFragment())
                    .addToBackStack(null)
                    .commit();
        });

        logoutBtn.setOnClickListener(v -> {
            prefs.edit().clear().apply();
            getParentFragmentManager().popBackStack(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new LoginFragment())
                    .commit();
        });

        return view;
    }

    private void playVideo(String url) {
        String videoId = extractVideoId(url);
        if (videoId == null) {
            Toast.makeText(getContext(), "Invalid YouTube URL", Toast.LENGTH_SHORT).show();
            return;
        }

        String html = "<html><body style='margin:0;padding:0;'>" +
                "<iframe width='100%' height='100%' " +
                "src='https://www.youtube.com/embed/" + videoId + "' " +
                "frameborder='0' allowfullscreen></iframe>" +
                "</body></html>";

        webView.loadData(html, "text/html", "utf-8");
    }

    // Extract video ID from YouTube URL
    public static String extractVideoId(String url) {
        if (url == null || url.isEmpty()) return null;

        // Format: youtube.com/watch?v=VIDEO_ID
        if (url.contains("watch?v=")) {
            String id = url.substring(url.indexOf("watch?v=") + 8);
            if (id.contains("&")) id = id.substring(0, id.indexOf("&"));
            return id;
        }

        // Format: youtu.be/VIDEO_ID
        if (url.contains("youtu.be/")) {
            String id = url.substring(url.indexOf("youtu.be/") + 9);
            if (id.contains("?")) id = id.substring(0, id.indexOf("?"));
            return id;
        }

        return null;
    }
}