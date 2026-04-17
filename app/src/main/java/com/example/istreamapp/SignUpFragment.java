package com.example.istreamapp; // <-- use YOUR package name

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

public class SignUpFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_signup, container, false);

        EditText fullNameField = view.findViewById(R.id.signup_fullname);
        EditText usernameField = view.findViewById(R.id.signup_username);
        EditText passwordField = view.findViewById(R.id.signup_password);
        EditText confirmField = view.findViewById(R.id.signup_confirm);
        Button createBtn = view.findViewById(R.id.btn_create_account);

        createBtn.setOnClickListener(v -> {
            String fullName = fullNameField.getText().toString().trim();
            String username = usernameField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();
            String confirm = confirmField.getText().toString().trim();

            if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirm)) {
                Toast.makeText(getContext(), "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            AppDatabase db = AppDatabase.getInstance(getContext());
            if (db.userDao().findByUsername(username) != null) {
                Toast.makeText(getContext(), "Username already taken", Toast.LENGTH_SHORT).show();
                return;
            }

            db.userDao().insert(new User(username, fullName, password));
            Toast.makeText(getContext(), "Account created! Please login.", Toast.LENGTH_SHORT).show();

            getParentFragmentManager().popBackStack(); // go back to login
        });

        return view;
    }
}