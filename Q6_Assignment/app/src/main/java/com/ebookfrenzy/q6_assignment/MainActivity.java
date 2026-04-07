package com.ebookfrenzy.q6_assignment; // Update to your package name

import android.Manifest;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

// Import your ViewBinding class
import com.ebookfrenzy.q6_assignment.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ActivityResultLauncher<String[]> permissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup runtime permissions for calling and reading phone state
        permissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                result -> {
                    Boolean callGranted = result.getOrDefault(Manifest.permission.CALL_PHONE, false);
                    Boolean stateGranted = result.getOrDefault(Manifest.permission.READ_PHONE_STATE, false);

                    if (!callGranted || !stateGranted) {
                        Toast.makeText(this, "Permissions required to demonstrate calls", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        // Request permissions immediately
        permissionLauncher.launch(new String[]{
                Manifest.permission.CALL_PHONE,
                Manifest.permission.READ_PHONE_STATE
        });

        // Set click listener for the call button
        binding.btnCall.setOnClickListener(v -> makeCall());
    }

    private void makeCall() {
        String phoneNumber = binding.etPhoneNumber.getText().toString().trim();

        if (!phoneNumber.isEmpty()) {
            Intent callIntent = new Intent(Intent.ACTION_CALL);
            callIntent.setData(Uri.parse("tel:" + phoneNumber));

            try {
                startActivity(callIntent);
            } catch (SecurityException e) {
                Toast.makeText(this, "Call permission denied", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Please enter a phone number", Toast.LENGTH_SHORT).show();
        }
    }
}