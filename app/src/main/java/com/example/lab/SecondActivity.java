package com.example.lab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // ПОЛУЧАЕМ ТЕКСТ ИЗ INTENT
        String message = getIntent().getStringExtra("EXTRA_MESSAGE");
        TextView textView = findViewById(R.id.textViewMessage);
        if (message != null) {
            textView.setText("Сообщение: " + message);
        }

        // КНОПКА ЗАКРЫТИЯ
        Button buttonFinish = findViewById(R.id.buttonFinish);
        buttonFinish.setOnClickListener(v -> {
            finish();  // Закрываем текущую Activity
        });
    }
}