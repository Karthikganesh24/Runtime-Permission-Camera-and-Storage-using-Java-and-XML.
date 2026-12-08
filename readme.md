# Ex.No: 6 – Runtime Permission (Camera and Storage)

## AIM

To develop a simple Android application to request Camera and Storage permissions at runtime using Android Studio.

## SOFTWARE REQUIRED

Android Studio (Minimum Giraffe)

Java

XML

Android Emulator or Android Mobile Device

## PROCEDURE

Open Android Studio and select File → New → New Project.

Enter the application name as EX6 and click Next.

Select the required Minimum SDK and click Next.

Select Empty Views Activity and click Finish.

Design the user interface in activity_main.xml with two buttons:

Request Camera Permission

Request Storage Permission

Declare the required permissions in AndroidManifest.xml.

Write the Java program in MainActivity.java to check and request permissions at runtime.

Use checkSelfPermission() to check whether permission is granted.

Use requestPermissions() to request permission from the user.

Handle the user's response using onRequestPermissionsResult().

Display Toast messages based on the permission status.

Run the application on an Android emulator or mobile device.

## PROGRAM

### Main.xml:
```
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:padding="24dp"
    tools:context=".MainActivity">

    <com.google.android.material.card.MaterialCardView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:cardCornerRadius="16dp"
        app:cardElevation="4dp"
        app:strokeWidth="1dp">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="24dp"
            android:gravity="center">

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/title_runtime_permission"
                android:textSize="20sp"
                android:textStyle="bold"
                android:textColor="?attr/colorPrimary"
                android:gravity="center" />

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="8dp"
                android:text="@string/desc_runtime_permission"
                android:textSize="14sp"
                android:textColor="?android:attr/textColorSecondary"
                android:gravity="center" />

            <com.google.android.material.button.MaterialButton
                android:id="@+id/btnCameraPermission"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="24dp"
                android:text="@string/btn_request_camera"
                android:textAllCaps="false"
                app:cornerRadius="8dp" />

            <com.google.android.material.button.MaterialButton
                android:id="@+id/btnStoragePermission"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="12dp"
                android:text="@string/btn_request_storage"
                android:textAllCaps="false"
                app:cornerRadius="8dp" />

        </LinearLayout>

    </com.google.android.material.card.MaterialCardView>

</LinearLayout>
```

### Activity.java:
```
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
```
## OUTPUT

![1.jpeg](output/1.jpeg)

![2.jpeg](output/2.jpeg)

## RESULT

Thus, a simple Android application to request Camera and Storage permissions at runtime using Android Studio was developed and executed successfully.