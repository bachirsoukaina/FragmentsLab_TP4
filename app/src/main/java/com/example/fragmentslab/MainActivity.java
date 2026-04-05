package com.example.fragmentslab;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private Button openProfileBtn999;
    private Button openControlBtn999;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        openProfileBtn999 = findViewById(R.id.openProfile999);
        openControlBtn999 = findViewById(R.id.openControl999);

        if (savedInstanceState == null) {
            showScreen999(new ProfilePanel999(), false);
        }

        openProfileBtn999.setOnClickListener(v -> showScreen999(new ProfilePanel999(), true));
        openControlBtn999.setOnClickListener(v -> showScreen999(new ControlPanel999(), true));
    }

    private void showScreen999(Fragment targetFragment999, boolean keepHistory999) {
        FragmentManager manager999 = getSupportFragmentManager();
        FragmentTransaction transaction999 = manager999.beginTransaction();

        transaction999.setReorderingAllowed(true);
        transaction999.replace(R.id.dynamicZone999, targetFragment999);

        if (keepHistory999) {
            transaction999.addToBackStack(null);
        }

        transaction999.commit();
    }
}