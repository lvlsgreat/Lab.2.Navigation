package com.example.lab;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class SecondActivity2 extends AppCompatActivity {

    private TextView tvName;
    private DatePicker datePicker;
    private TimePicker timePicker;
    private Button btnOk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second2);

        tvName = findViewById(R.id.tv_name);
        datePicker = findViewById(R.id.datePicker);
        timePicker = findViewById(R.id.timePicker);
        btnOk = findViewById(R.id.btn_ok);

        String userName = getIntent().getStringExtra("USER_NAME");
        if (userName != null && !userName.isEmpty()) {
            tvName.setText("Привет, " + userName + "!");
        } else {
            tvName.setText("Привет, гость!");
        }

        btnOk.setOnClickListener(v -> {
            int day = datePicker.getDayOfMonth();
            int month = datePicker.getMonth() + 1;
            int year = datePicker.getYear();

            int hour = timePicker.getHour();
            int minute = timePicker.getMinute();

            String selectedDate = day + "." + month + "." + year + " " + hour + ":" + minute;

            Intent resultIntent = new Intent();
            resultIntent.putExtra("SELECTED_DATE", selectedDate);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}