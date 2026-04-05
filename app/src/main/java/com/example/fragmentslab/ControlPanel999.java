package com.example.fragmentslab;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ControlPanel999 extends Fragment {

    private TextView levelText999;
    private SeekBar levelBar999;

    private int currentLevel999 = 0;
    private static final String SAVE_LEVEL999 = "SAVE_LEVEL999";

    public ControlPanel999() {
        super(R.layout.panel_control_999);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        levelText999 = view.findViewById(R.id.levelText999);
        levelBar999 = view.findViewById(R.id.levelBar999);

        if (savedInstanceState != null) {
            currentLevel999 = savedInstanceState.getInt(SAVE_LEVEL999, 0);
            levelBar999.setProgress(currentLevel999);
            levelText999.setText("Niveau : " + currentLevel999);
        }

        levelBar999.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentLevel999 = progress;
                levelText999.setText("Niveau : " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(SAVE_LEVEL999, currentLevel999);
    }
}