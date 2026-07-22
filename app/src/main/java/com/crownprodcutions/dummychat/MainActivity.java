package com.crownprodcutions.dummychat;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.crownprodcutions.easychat.EasyChat;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestore;

public class MainActivity extends AppCompatActivity {
    FirebaseFirestore ChatAppfirestore;
    FirebaseDatabase chatdatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

//
        ChatAppfirestore = FirebaseFirestore.getInstance();
        chatdatabase = FirebaseDatabase.getInstance();

        LinearLayout parentlayout = findViewById(R.id.main);
        EasyChat easyChat = new EasyChat(parentlayout, chatdatabase, ChatAppfirestore, this);

        EasyChat.debugmode = true;
        boolean status =   EasyChat.initialization();
        EasyChat.WriteLog(status + "");
        EasyChat.ChatListtheme("#FFFFF0");

        // EasyChat.checkreciveronline(chatId);

        EasyChat.loadchat();

        EasyChat.setonline(EasyChat.GetUser, true);

    }

    @Override
    protected void onResume() {
        super.onResume();

        EasyChat.setonline(EasyChat.GetUser, true);
    }

    @Override
    protected void onPause() {
        super.onPause();
        EasyChat.setonline(EasyChat.GetUser, false);

    }
}