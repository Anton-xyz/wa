package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class SecondActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MessageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        recyclerView = findViewById(R.id.recyclerViewSecond);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MessageAdapter(ChatData.getInstance().getMessageList(), false);
        recyclerView.setAdapter(adapter);

        EditText etReply = findViewById(R.id.etReply);
        Button btnReply = findViewById(R.id.btnReply);

        btnReply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String reply = etReply.getText().toString().trim();
                if (!reply.isEmpty()) {
                    ChatData.getInstance().addMessage(new Message(reply, false)); // balasan orang
                    adapter.notifyItemInserted(ChatData.getInstance().getMessageList().size() - 1);
                    recyclerView.scrollToPosition(ChatData.getInstance().getMessageList().size() - 1);
                    etReply.setText("");
                    finish();
                }
            }
        });
    }
}
