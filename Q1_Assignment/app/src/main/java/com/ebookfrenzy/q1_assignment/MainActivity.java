package com.ebookfrenzy.q1_assignment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ebookfrenzy.q1_assignment.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    // Declare the ViewBinding object
    private ActivityMainBinding binding;

    // Declare the launcher for selecting media files
    private ActivityResultLauncher<Intent> mediaPickerLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Create a MediaController to provide limited controls (play, pause, timeline)
        MediaController mediaController = new MediaController(this);

        // Anchor the controls to the VideoView via ViewBinding
        mediaController.setAnchorView(binding.videoView);
        binding.videoView.setMediaController(mediaController);

        // Initialize the media picker launcher
        mediaPickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri selectedMediaUri = result.getData().getData();
                        if (selectedMediaUri != null) {
                            // Set the selected URI and start playing
                            binding.videoView.setVideoURI(selectedMediaUri);
                            binding.videoView.requestFocus();
                            binding.videoView.start();
                        }
                    }
                }
        );

        // Set up the button click listener to launch the file picker
        binding.btnSelectMedia.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            // Allow both audio and video files
            intent.setType("*/*");
            String[] mimeTypes = {"audio/*", "video/*"};
            intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
            mediaPickerLauncher.launch(intent);
        });
    }
}