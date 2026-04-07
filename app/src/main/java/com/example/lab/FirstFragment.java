package com.example.lab;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.lab.MainActivity2;

import com.example.lab.lab3.LinearChatFragment;
import com.example.lab.lab3.ConstraintChatFragment;
import com.example.lab.lab3.ImageViewerFragment;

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

    /**
     * БИЗНЕС-ЗАДАЧА ДЛЯ INTENT FLAGS:
     * В приложении есть экран "Выход" (SecondActivity).
     * После перехода на него пользователь не должен возвращаться
     * к предыдущему экрану через кнопку "Назад", так как это
     * нарушает логику выхода из системы/завершения сессии.
     * Используются флаги: FLAG_ACTIVITY_CLEAR_TOP и FLAG_ACTIVITY_NEW_TASK.
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 50, 50, 50);

        Button callbackButton = new Button(getContext());
        callbackButton.setText("1. Вызвать колбэк");
        callbackButton.setOnClickListener(v -> {
            listener.onButtonClick("Привет от фрагмента!");
            Toast.makeText(getContext(), "Колбэк вызван!", Toast.LENGTH_SHORT).show();
        });

        Button intentButton = new Button(getContext());
        intentButton.setText("2. Открыть SecondActivity (с флагами)");
        intentButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), SecondActivity.class);
            intent.putExtra("EXTRA_MESSAGE", "Это сообщение из фрагмента");

            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);

            startActivity(intent);
        });


        Button backstackButton = new Button(getContext());
        backstackButton.setText("3. Запустить мастер заказа (3 шага)");
        backstackButton.setOnClickListener(v -> {
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, new Step1Fragment());
            transaction.addToBackStack("master");
            transaction.commit();
        });

        Button linearChatButton = new Button(getContext());
        linearChatButton.setText("4. LinearLayout Чат");
        linearChatButton.setOnClickListener(v -> {
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, new LinearChatFragment());
            transaction.addToBackStack("linear_chat");
            transaction.commit();
        });

        Button constraintChatButton = new Button(getContext());
        constraintChatButton.setText("5. ConstraintLayout Чат");
        constraintChatButton.setOnClickListener(v -> {
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, new ConstraintChatFragment());
            transaction.addToBackStack("constraint_chat");
            transaction.commit();
        });

        Button imageViewerButton = new Button(getContext());
        imageViewerButton.setText("6. FrameLayout Просмотрщик");
        imageViewerButton.setOnClickListener(v -> {
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, new ImageViewerFragment());
            transaction.addToBackStack("image_viewer");
            transaction.commit();
        });

        Button intentLabButton = new Button(getContext());
        intentLabButton.setText("7. ЛР4 - Передача данных (Intent)");
        intentLabButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), MainActivity2.class);
            startActivity(intent);
        });

        layout.addView(intentLabButton);

        layout.addView(callbackButton);
        layout.addView(intentButton);
        layout.addView(backstackButton);
        layout.addView(linearChatButton);
        layout.addView(constraintChatButton);
        layout.addView(imageViewerButton);

        return layout;
    }
}