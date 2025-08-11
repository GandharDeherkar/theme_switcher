package com.v2v.themeswitcher;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    Switch theme_switch;
    private static final String PREFS= "theme_prefs";
    private static final String DARK_MODE= "dark_mode";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        SharedPreferences prefs =  getSharedPreferences(PREFS,MODE_PRIVATE);
        boolean dark = prefs.getBoolean(DARK_MODE,false);
        super.onCreate(savedInstanceState);
        setTheme(dark?R.style.Apptheme_Dark:R.style.Apptheme);
        setContentView(R.layout.activity_main);
        theme_switch = findViewById(R.id.theme);
        theme_switch.setChecked(dark);

        theme_switch.setOnCheckedChangeListener((v,state)->{
          prefs.edit().putBoolean(DARK_MODE,state).apply();
          recreate();
        });
    }

}