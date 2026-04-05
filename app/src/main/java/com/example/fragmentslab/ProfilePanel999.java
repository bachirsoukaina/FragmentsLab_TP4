package com.example.fragmentslab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfilePanel999 extends Fragment {

    private TextView messageArea999;
    private Button actionHello999;

    public ProfilePanel999() {
        super(R.layout.panel_profile_999);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        messageArea999 = view.findViewById(R.id.messageArea999);
        actionHello999 = view.findViewById(R.id.actionHello999);

        actionHello999.setOnClickListener(v -> {
            messageArea999.setText("Salut depuis la vue A !");
        });
    }
}