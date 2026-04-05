package com.example.lab;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class FirstFragment extends Fragment {

    public interface OnButtonClickListener {
        void onButtonClick(String message);
    }

    private OnButtonClickListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnButtonClickListener) {
            listener = (OnButtonClickListener) context;
        } else {
            throw new RuntimeException("Activity must implement OnButtonClickListener");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Button button = new Button(getContext());
        button.setText("Нажми меня!");
        button.setAllCaps(false);

        button.setOnClickListener(v -> {
            listener.onButtonClick("Привет от фрагмента!");
            Toast.makeText(getContext(), "Колбэк вызван!", Toast.LENGTH_SHORT).show();
        });

        return button;
    }
}