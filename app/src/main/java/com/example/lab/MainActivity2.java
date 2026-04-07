package com.example.lab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private EditText editName;
    private Button btnOpen;
    private TextView tvResult;

    private final ActivityResultLauncher<Intent> datePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String date = result.getData().getStringExtra("SELECTED_DATE");
                    tvResult.setText("Выбранная дата: " + date);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        editName = findViewById(R.id.edit_name);
        btnOpen = findViewById(R.id.btn_open);
        tvResult = findViewById(R.id.tv_result);

        btnOpen.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();

            Intent intent = new Intent(MainActivity2.this, SecondActivity2.class);
            intent.putExtra("USER_NAME", name);
            datePickerLauncher.launch(intent);
        });
    }
}