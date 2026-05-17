package com.example.moodlift;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

/**
 * AboutActivity
 *
 * Displays:
 *  - App description paragraph
 *  - "Created by Atharva" section
 *  - A Pema Chödrön inspirational quote card
 *
 * Bottom nav shows "About" as selected; tapping Home returns to MainActivity.
 */
public class AboutActivity extends AppCompatActivity {

    // ---- Bottom Nav References ----
    private View navHomeAbout;
    private View navAboutAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Link bottom nav items
        navHomeAbout  = findViewById(R.id.navHomeAbout);
        navAboutAbout = findViewById(R.id.navAboutAbout);

        // ---- Bottom Nav Listeners ----

        // Home — navigate back to MainActivity (clearing the back-stack above it)
        navHomeAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AboutActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
            }
        });

        // About — already on About, no action
        navAboutAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Already on About screen; do nothing
            }
        });
    }
}
