package com.example.lab.lab3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.lab.R;

public class ImageViewerFragment extends Fragment {

    private ImageView imageView;
    private ImageButton btnNext;
    private int[] images = {
            R.drawable.image1,
            R.drawable.image2,
            R.drawable.image3
    };
    private int currentIndex = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_image_viewer, container, false);

        imageView = view.findViewById(R.id.image_view);
        btnNext = view.findViewById(R.id.btn_next);

        imageView.setImageResource(images[0]);

        btnNext.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % images.length;
            imageView.setImageResource(images[currentIndex]);
            Toast.makeText(getContext(), "Картинка " + (currentIndex + 1), Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}