package com.ebookfrenzy.q4_assignment;

import android.Manifest;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.ebookfrenzy.q4_assignment.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ActivityResultLauncher<String[]> permissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup permission launcher
        permissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                result -> {
                    Boolean sendGranted = result.getOrDefault(Manifest.permission.SEND_SMS, false);
                    Boolean receiveGranted = result.getOrDefault(Manifest.permission.RECEIVE_SMS, false);
                    if (!sendGranted || !receiveGranted) {
                        Toast.makeText(this, "Permissions required for SMS functionality", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        // Request necessary permissions at runtime
        requestSmsPermissions();

        // Handle Send Button Click
        binding.btnSend.setOnClickListener(v -> sendSms());
    }

    private void requestSmsPermissions() {
        // Android 13+ requires POST_NOTIFICATIONS permission
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(new String[]{
                    Manifest.permission.SEND_SMS,
                    Manifest.permission.RECEIVE_SMS,
                    Manifest.permission.POST_NOTIFICATIONS
            });
        } else {
            permissionLauncher.launch(new String[]{
                    Manifest.permission.SEND_SMS,
                    Manifest.permission.RECEIVE_SMS
            });
        }
    }

    private void sendSms() {
        String phoneNumber = binding.etPhoneNumber.getText().toString().trim();
        String message = binding.etMessage.getText().toString().trim();

        if (!phoneNumber.isEmpty() && !message.isEmpty()) {
            try {
                // Get the default instance of the SmsManager
                SmsManager smsManager = SmsManager.getDefault();
                smsManager.sendTextMessage(phoneNumber, null, message, null, null);
                Toast.makeText(this, "SMS Sent Successfully!", Toast.LENGTH_SHORT).show();

                // Clear inputs after sending
                binding.etPhoneNumber.setText("");
                binding.etMessage.setText("");
            } catch (Exception e) {
                Toast.makeText(this, "Failed to send SMS.", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        } else {
            Toast.makeText(this, "Please enter both phone number and message", Toast.LENGTH_SHORT).show();
        }
    }
}