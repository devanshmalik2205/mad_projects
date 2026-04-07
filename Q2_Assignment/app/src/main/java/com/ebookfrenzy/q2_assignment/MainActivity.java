package com.ebookfrenzy.q2_assignment;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ebookfrenzy.q2_assignment.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private Uri mediaUri;

    // Launcher for capturing and saving an image
    private final ActivityResultLauncher<Uri> takePictureLauncher = registerForActivityResult(
            new ActivityResultContracts.TakePicture(),
            success -> {
                if (success) {
                    Toast.makeText(this, "Image saved to Gallery!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Capture cancelled.", Toast.LENGTH_SHORT).show();
                }
            }
    );

    // Launcher for recording and saving a video
    private final ActivityResultLauncher<Uri> captureVideoLauncher = registerForActivityResult(
            new ActivityResultContracts.CaptureVideo(),
            success -> {
                if (success) {
                    Toast.makeText(this, "Video saved to Gallery!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Recording cancelled.", Toast.LENGTH_SHORT).show();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set click listeners
        binding.btnCaptureImage.setOnClickListener(v -> captureImage());
        binding.btnRecordVideo.setOnClickListener(v -> recordVideo());
    }

    private void captureImage() {
        // Create a blank entry in the MediaStore (Gallery/Pictures) to hold the image
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.TITLE, "New Image");
        values.put(MediaStore.Images.Media.DESCRIPTION, "Captured via App");

        // Get the URI of the newly created blank entry
        mediaUri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        if (mediaUri != null) {
            // Launch the camera app, instructing it to save the output to our URI
            takePictureLauncher.launch(mediaUri);
        }
    }

    private void recordVideo() {
        // Create a blank entry in the MediaStore (Gallery/Movies) to hold the video
        ContentValues values = new ContentValues();
        values.put(MediaStore.Video.Media.TITLE, "New Video");
        values.put(MediaStore.Video.Media.DESCRIPTION, "Recorded via App");

        // Get the URI of the newly created blank entry
        mediaUri = getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values);

        if (mediaUri != null) {
            // Launch the camera app, instructing it to save the output to our URI
            captureVideoLauncher.launch(mediaUri);
        }
    }
}