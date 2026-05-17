package com.example.moodlift;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/**
 * SplashActivity
 *
 * This is the first screen users see when they open MoodLift.
 * It displays the app logo, name, tagline, and a "Get Started" button.
 * Clicking the button navigates the user to MainActivity (mood selector).
 */
public class SplashActivity extends AppCompatActivity {

    // ---- UI References ----
    private Button btnGetStarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Link UI elements to Java variables
        btnGetStarted = findViewById(R.id.btnGetStarted);

        // "Get Started" button click → navigate to Home (mood selection)
        btnGetStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                // Fade transition to make the change feel smooth
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish(); // Close splash so user can't go back to it with Back button
            }
        });
    }
}
