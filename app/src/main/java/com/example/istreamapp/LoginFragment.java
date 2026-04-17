package com.example.istreamapp; // <-- use YOUR package name

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class LoginFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);

        EditText usernameField = view.findViewById(R.id.login_username);
        EditText passwordField = view.findViewById(R.id.login_password);
        Button loginBtn = view.findViewById(R.id.btn_login);
        Button signupBtn = view.findViewById(R.id.btn_goto_signup);

        loginBtn.setOnClickListener(v -> {
            String username = usernameField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = AppDatabase.getInstance(getContext()).userDao().login(username, password);
            if (user != null) {
                // Save logged-in user
                SharedPreferences prefs = requireContext().getSharedPreferences("session", 0);
                prefs.edit().putString("username", username).apply();

                Toast.makeText(getContext(), "Welcome " + user.getFullName(), Toast.LENGTH_SHORT).show();

                getParentFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new HomeFragment())
                        .commit();
            } else {
                Toast.makeText(getContext(), "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });

        signupBtn.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new SignUpFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}