package com.example.ex6;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Unique Request Codes for permissions
    private static final int CAMERA_PERMISSION_CODE = 100;
    private static final int STORAGE_PERMISSION_CODE = 101;

    private Button btnCameraPermission;
    private Button btnStoragePermission;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Edge-to-edge window insets padding configuration
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI Buttons
        btnCameraPermission = findViewById(R.id.btnCameraPermission);
        btnStoragePermission = findViewById(R.id.btnStoragePermission);

        // Set Click Listeners
        btnCameraPermission.setOnClickListener(v -> checkAndRequestCameraPermission());
        btnStoragePermission.setOnClickListener(v -> checkAndRequestStoragePermission());
    }

    /**
     * Checks and requests Camera permission at runtime.
     */
    private void checkAndRequestCameraPermission() {
        // Using checkSelfPermission() to check if permission is already granted
        if (checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Camera Permission Already Granted", Toast.LENGTH_SHORT).show();
        } else {
            // Using requestPermissions() to show system permission dialog
            requestPermissions(new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
        }
    }

    /**
     * Checks and requests Storage permission at runtime.
     * Compatible with Android 13 (API 33+) using READ_MEDIA_IMAGES and older versions using READ_EXTERNAL_STORAGE.
     */
    private void checkAndRequestStoragePermission() {
        String storagePermission;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            storagePermission = Manifest.permission.READ_MEDIA_IMAGES;
        } else {
            storagePermission = Manifest.permission.READ_EXTERNAL_STORAGE;
        }

        // Using checkSelfPermission() to check storage permission state
        if (checkSelfPermission(storagePermission) == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Storage Permission Already Granted", Toast.LENGTH_SHORT).show();
        } else {
            // Using requestPermissions() to request storage permission
            requestPermissions(new String[]{storagePermission}, STORAGE_PERMISSION_CODE);
        }
    }

    /**
     * Callback received when a permission request has been completed by the user.
     */
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Camera Permission Granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Camera Permission Denied", Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == STORAGE_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Storage Permission Granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Storage Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}