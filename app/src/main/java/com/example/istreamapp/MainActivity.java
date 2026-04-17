package com.example.istreamapp; // <-- use YOUR package name

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            // Check if user already logged in
            SharedPreferences prefs = getSharedPreferences("session", 0);
            String currentUser = prefs.getString("username", null);

            Fragment startFragment = (currentUser != null) ? new HomeFragment() : new LoginFragment();

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, startFragment)
                    .commit();
        }
    }
}