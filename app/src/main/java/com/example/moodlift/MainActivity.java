package com.example.moodlift;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

/**
 * MainActivity — Home Screen
 *
 * Displays a 2×2 grid of mood cards (Happy, Sad, Anxious, Angry).
 * Tapping any card passes the selected mood to AffirmationActivity.
 * Bottom nav allows switching to AboutActivity.
 */
public class MainActivity extends AppCompatActivity {

    // ---- Mood card views ----
    private CardView cardHappy;
    private CardView cardSad;
    private CardView cardAnxious;
    private CardView cardAngry;

    // ---- Bottom nav views ----
    private View navHome;
    private View navAbout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link mood cards
        cardHappy   = findViewById(R.id.cardHappy);
        cardSad     = findViewById(R.id.cardSad);
        cardAnxious = findViewById(R.id.cardAnxious);
        cardAngry   = findViewById(R.id.cardAngry);

        // Link bottom nav
        navHome  = findViewById(R.id.navHome);
        navAbout = findViewById(R.id.navAbout);

        // ---- Mood card click listeners ----
        // Each card passes the mood name, emoji, and affirmation list key to AffirmationActivity

        cardHappy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAffirmation("Happy", "😊");
            }
        });

        cardSad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAffirmation("Sad", "😢");
            }
        });

        cardAnxious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAffirmation("Anxious", "😰");
            }
        });

        cardAngry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openAffirmation("Angry", "😡");
            }
        });

        // ---- Bottom navigation listeners ----

        // Home — already here, no action needed
        navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Already on Home screen; do nothing
            }
        });

        // About — navigate to AboutActivity
        navAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }

    /**
     * Helper method — opens AffirmationActivity and passes the selected mood info.
     *
     * @param moodName  The name of the mood, e.g. "Happy"
     * @param moodEmoji The emoji representing the mood, e.g. "😊"
     */
    private void openAffirmation(String moodName, String moodEmoji) {
        Intent intent = new Intent(MainActivity.this, AffirmationActivity.class);
        intent.putExtra(AffirmationActivity.EXTRA_MOOD_NAME,  moodName);
        intent.putExtra(AffirmationActivity.EXTRA_MOOD_EMOJI, moodEmoji);
        startActivity(intent);
        overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
    }
}
