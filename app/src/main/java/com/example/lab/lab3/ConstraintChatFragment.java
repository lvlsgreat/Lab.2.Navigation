package com.example.lab.lab3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.lab.R;

public class ConstraintChatFragment extends Fragment {

    private LinearLayout chatContainer;
    private EditText editMessage;
    private Button btnSend;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_constraint_chat, container, false);

        chatContainer = view.findViewById(R.id.chat_container);
        editMessage = view.findViewById(R.id.edit_message);
        btnSend = view.findViewById(R.id.btn_send);

        btnSend.setOnClickListener(v -> {
            String message = editMessage.getText().toString().trim();
            if (!message.isEmpty()) {
                addMessage(message);
                editMessage.setText("");
            } else {
                Toast.makeText(getContext(), "Введите сообщение", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void addMessage(String text) {
        TextView messageView = new TextView(getContext());
        messageView.setText(text);
        messageView.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);
        messageView.setPadding(16, 12, 16, 12);
        messageView.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        chatContainer.addView(messageView);
    }
}