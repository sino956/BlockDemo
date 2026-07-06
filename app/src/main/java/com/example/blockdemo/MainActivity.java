package com.example.blockdemo;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.Switch;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        Button btnAccessibility = findViewById(R.id.btnAccessibility);
        ImageView btnInfo = findViewById(R.id.btnInfo);
        btnInfo.setOnClickListener(v -> {
            MessageBien();
        });

        Switch switchYoutube = findViewById(R.id.switchYoutube);
        Switch switchInstagram = findViewById(R.id.switchInstagram);


        // stocker des valeurs
        SharedPreferences prefs = getSharedPreferences("brochachoPrefs", MODE_PRIVATE);
        boolean isFirstRun = prefs.getBoolean("premiereOuverture", true);

        if (isFirstRun) {
            MessageBien();
            prefs.edit().putBoolean("premiereOuverture", false).apply();
        }
        switchYoutube.setChecked(prefs.getBoolean("bloquerYTB", false));
        switchInstagram.setChecked(prefs.getBoolean("bloquerInsta", false));

        btnAccessibility.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            startActivity(intent);
        });

        switchYoutube.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("bloquerYTB", isChecked ).apply();
        });
        switchInstagram.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("bloquerInsta", isChecked ).apply();
        });
    }

    private void MessageBien() {
        new AlertDialog.Builder(this)
                .setTitle("welcome to BlockDemo")
                .setMessage("This tool blocks Reels and Shorts without making the app unusable\n\n" +
                        "This is my very first coding project; please be gentle. It is 100% open-source, and the code is fully available on my GitHub.\n\n" +
                        "You must allow accessibility settings even if your phone warns you\n\n" +
                        "Feel free to report bugs or other issues (battery drain, malfunctions, not working on certain tabs, etc.).\n\n" +
                        "I didn't include TikTok because there's no point targeting a specific feature when the entire app is designed for watching short videos; plus, on Android, you already have built-in functions to block an entire app (and I was lazy tbh).\n\n" +
                        "I hope the app will be useful to you." +
                        "")
                .setPositiveButton("Oki", null)
                .setCancelable(false)
                .show();
            }
}