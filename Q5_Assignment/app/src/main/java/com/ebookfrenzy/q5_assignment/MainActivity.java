package com.ebookfrenzy.q5_assignment; // Make sure this matches your project's package name

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// Import your ViewBinding class
import com.ebookfrenzy.q5_assignment.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set click listener to send email
        binding.btnSendEmail.setOnClickListener(v -> sendEmail());

        // Set click listener to open the inbox
        binding.btnOpenInbox.setOnClickListener(v -> openEmailInbox());
    }

    private void sendEmail() {
        // Fetch text from inputs
        String recipient = binding.etEmailTo.getText().toString().trim();
        String subject = binding.etSubject.getText().toString().trim();
        String message = binding.etMessage.getText().toString().trim();

        // Basic validation
        if (recipient.isEmpty() || subject.isEmpty() || message.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Use ACTION_SENDTO with 'mailto:' to ensure only email apps respond
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
        emailIntent.setData(Uri.parse("mailto:"));
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{recipient});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        emailIntent.putExtra(Intent.EXTRA_TEXT, message);

        try {
            // Launch the chooser to let the user pick Gmail, Outlook, etc.
            startActivity(Intent.createChooser(emailIntent, "Choose an Email client:"));

            // Clear inputs after opening email client
            binding.etEmailTo.setText("");
            binding.etSubject.setText("");
            binding.etMessage.setText("");
        } catch (ActivityNotFoundException ex) {
            Toast.makeText(this, "No email clients installed.", Toast.LENGTH_SHORT).show();
        }
    }

    private void openEmailInbox() {
        // Create an Intent to open the default email app to check received emails
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_APP_EMAIL);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            // Fallback if the device doesn't map CATEGORY_APP_EMAIL correctly
            Toast.makeText(this, "No default email app found to view inbox.", Toast.LENGTH_SHORT).show();
        }
    }
}