package com.yashradadiya.societyreports.ui;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class LoginActivity extends Activity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Note: this is a design-only placeholder. SetContentView to actual layout when importing.
        Button b = new Button(this);
        b.setText("Login (Design Placeholder)");
        b.setOnClickListener(v -> Toast.makeText(this, "Design: Login clicked", Toast.LENGTH_SHORT).show());
        setContentView(b);
    }
}
