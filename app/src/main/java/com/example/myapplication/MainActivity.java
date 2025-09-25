package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MessageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MessageAdapter(ChatData.getInstance().getMessageList(), true);
        recyclerView.setAdapter(adapter);

        EditText etMessage = findViewById(R.id.etMessage);
        Button btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = etMessage.getText().toString().trim();
                if (!message.isEmpty()) {
                    ChatData.getInstance().addMessage(new Message(message, true));
                    adapter.notifyItemInserted(ChatData.getInstance().getMessageList().size() - 1);
                    recyclerView.scrollToPosition(ChatData.getInstance().getMessageList().size() - 1);

                    Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                    startActivity(intent);

                    etMessage.setText("");
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
        if (!ChatData.getInstance().getMessageList().isEmpty()) {
            recyclerView.scrollToPosition(ChatData.getInstance().getMessageList().size() - 1);
        }
    }
}
