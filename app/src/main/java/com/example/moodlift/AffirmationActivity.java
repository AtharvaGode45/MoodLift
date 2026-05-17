package com.example.moodlift;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * AffirmationActivity
 *
 * Displays the selected mood's emoji and name, then shows a
 * randomly-picked affirmation quote for that mood.
 *
 * Buttons:
 *  • "✨ New Affirmation" — picks another random quote for the same mood
 *  • "← Back to Moods"   — goes back to MainActivity
 */
public class AffirmationActivity extends AppCompatActivity {

    // Intent extra keys — used by MainActivity to pass mood data
    public static final String EXTRA_MOOD_NAME  = "extra_mood_name";
    public static final String EXTRA_MOOD_EMOJI = "extra_mood_emoji";

    // ---- UI References ----
    private TextView tvMoodEmoji;
    private TextView tvMoodName;
    private TextView tvAffirmationText;
    private Button   btnNewAffirmation;
    private Button   btnBackToMoods;

    // ---- Bottom Nav References ----
    private View navHomeAff;
    private View navAboutAff;

    // ---- State ----
    private String currentMoodName;  // e.g., "Happy"
    private final Random random = new Random();

    // Affirmation quotes mapped by mood name
    private final Map<String, List<String>> moodAffirmations = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_affirmation);

        // Link UI elements
        tvMoodEmoji       = findViewById(R.id.tvMoodEmoji);
        tvMoodName        = findViewById(R.id.tvMoodName);
        tvAffirmationText = findViewById(R.id.tvAffirmationText);
        btnNewAffirmation = findViewById(R.id.btnNewAffirmation);
        btnBackToMoods    = findViewById(R.id.btnBackToMoods);
        navHomeAff        = findViewById(R.id.navHomeAff);
        navAboutAff       = findViewById(R.id.navAboutAff);

        // Populate affirmations data
        setupAffirmations();

        // Read mood data passed from MainActivity
        String moodName  = getIntent().getStringExtra(EXTRA_MOOD_NAME);
        String moodEmoji = getIntent().getStringExtra(EXTRA_MOOD_EMOJI);

        // Fallback in case extras are missing
        if (moodName  == null) moodName  = "Happy";
        if (moodEmoji == null) moodEmoji = "😊";

        currentMoodName = moodName;

        // Display mood info
        tvMoodEmoji.setText(moodEmoji);
        tvMoodName.setText(moodName);

        // Show a random affirmation for this mood
        showRandomAffirmation();

        // ---- Button Listeners ----

        // "New Affirmation" — pick another quote
        btnNewAffirmation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRandomAffirmation();
            }
        });

        // "Back to Moods" — return to Home screen
        btnBackToMoods.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // MainActivity is already in the back stack
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });

        // ---- Bottom Nav Listeners ----

        navHomeAff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Go back to Home
                Intent intent = new Intent(AffirmationActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });

        navAboutAff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AffirmationActivity.this, AboutActivity.class);
                startActivity(intent);
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }

    /**
     * Picks a random affirmation for the current mood and displays it.
     */
    private void showRandomAffirmation() {
        List<String> quotes = moodAffirmations.get(currentMoodName);

        if (quotes == null || quotes.isEmpty()) {
            tvAffirmationText.setText("\"You are doing great. Keep going.\"");
            return;
        }

        // Pick a random index
        int index = random.nextInt(quotes.size());
        tvAffirmationText.setText("\"" + quotes.get(index) + "\"");
    }

    /**
     * Sets up the affirmation lists for each mood.
     * Add more quotes here to expand the content.
     */
    private void setupAffirmations() {
        moodAffirmations.put("Happy", Arrays.asList(
                "Your joy is contagious — keep spreading the light.",
                "You radiate warmth wherever you go.",
                "Today is a gift, and you're making the most of it.",
                "Your smile has the power to brighten someone's whole day.",
                "Happiness is your natural state. Welcome home."
        ));

        moodAffirmations.put("Sad", Arrays.asList(
                "It's okay to feel this way. Every storm runs out of rain.",
                "Your feelings are valid. Give yourself permission to heal.",
                "Even the darkest night will end, and the sun will rise.",
                "You are not alone. Lean on those who love you.",
                "This pain is temporary. Your strength is permanent."
        ));

        moodAffirmations.put("Anxious", Arrays.asList(
                "Breathe. You have survived every difficult moment so far.",
                "One step at a time. You don't have to figure it all out today.",
                "You are safe. Right here, right now — you are okay.",
                "Release what you cannot control. Focus on what you can.",
                "Your courage is bigger than your fear."
        ));

        moodAffirmations.put("Angry", Arrays.asList(
                "Your feelings are valid. Let them pass like clouds.",
                "Pause, breathe, and choose your response with wisdom.",
                "You are in control of how you feel and what you do next.",
                "Anger is a signal — listen to it, then let it go.",
                "Peace begins with a single breath. Take it now."
        ));
    }
}
