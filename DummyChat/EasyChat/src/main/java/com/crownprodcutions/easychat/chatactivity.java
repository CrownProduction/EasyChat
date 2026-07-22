package com.crownprodcutions.easychat;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import static com.crownprodcutions.easychat.EasyChat.WriteLog;
import static com.crownprodcutions.easychat.EasyChat.sendmsg;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;

import de.hdodenhof.circleimageview.CircleImageView;

public class chatactivity extends AppCompatActivity {


    // Root
    LinearLayout main;

    // Top Bar
    LinearLayout topBar;
    ImageButton btnBack;
    CircleImageView profileImage;
    LinearLayout layoutContactInfo;
    TextView userName;
    public static TextView userStatus;

    // Chat Area
    RecyclerView chatRecyclerView;
    FloatingActionButton fabScrollDown;

    // Input Bar
    LinearLayout inputBar;
    ImageButton btnEmoji;
    EditText messageInput;
    ImageButton btnAttach;
    ImageButton btnCamera;

    // Send / Mic Switcher
    ViewSwitcher switcherSendMic;
    ImageButton btnMic;
    ImageButton btnSend;

    // Recording Layout
    LinearLayout layoutRecordingBar;
    ImageButton btnCancelRecord;
    public static View waveformView, UserOnline;
    TextView tvRecordTimer;
    View viewRecordDot;

    ChatAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findviewbyid_();

        String chatId = getIntent().getStringExtra("Chatid");
        String senderId = getIntent().getStringExtra("Senderid");
        String receiverId = getIntent().getStringExtra("receiverId");



        WriteLog(chatId +  "  " + senderId + "  " + receiverId);
        String recivername = getIntent().getStringExtra("recivername") + EasyChat.getString("UserInfo");
        userName.setText(recivername);
        Bitmap bitmap = getIntent().getParcelableExtra("reciverimage");

        Glide.with(chatactivity.this)
                .load("")
                .placeholder(new BitmapDrawable(getResources(), bitmap))
                .error(new BitmapDrawable(getResources(), bitmap))
                .fallback(new BitmapDrawable(getResources(), bitmap))
                .into(profileImage);



        EditText messageInput = findViewById(R.id.messageInput);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);
        EdgeToEdge.enable(this);
        messageInput.requestFocus();

        messageInput.post(() -> {
            InputMethodManager imm =
                    (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            imm.showSoftInput(messageInput, InputMethodManager.SHOW_IMPLICIT);
        });
        View root = findViewById(R.id.main);



        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
            Insets system = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(
                    system.left,
                    system.top,
                    system.right,
                    Math.max(system.bottom, ime.bottom)
            );

            return insets;
        });


        btnEmoji.setOnClickListener(v -> {
            // Hide keyboard
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) imm.hideSoftInputFromWindow(messageInput.getWindowToken(), 0);

            // Show custom emoji picker fragment/bottom sheet
            EmojiBottomSheet emojiSheet = new EmojiBottomSheet(emoji -> {
                int cursor = messageInput.getSelectionStart();
                messageInput.getText().insert(cursor, emoji);
            });
            emojiSheet.show(getSupportFragmentManager(), "emoji");
        });

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!messageInput.getText().toString().isEmpty()) {
                    sendmsg(chatId, EasyChat.GetUser, receiverId
                            , messageInput.getText().toString().trim(),
                            "TEXT", null,
                            null,messageInput,null,null);
                }
            }
        });
        if (EasyChat.reciverOnline) {
            UserOnline.setVisibility(VISIBLE);
            userStatus.setVisibility(VISIBLE);
        } else {
            UserOnline.setVisibility(GONE);

            userStatus.setVisibility(GONE);
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        checkistyping(chatId);
        EasyChat.checkreciveronline(chatId);

        Loadchatmessages(chatId);
    }

    private void Loadchatmessages(String Chatid) {


        ArrayList<ChatMessageModel> chatList = new ArrayList<>();
        ChatAdapter adapter = new ChatAdapter(this, chatList, EasyChat.GetUser);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true);

        chatRecyclerView.setLayoutManager(layoutManager);
        chatRecyclerView.setAdapter(adapter);

        DatabaseReference messagesRef = EasyChat.chatdb.getReference()
                .child("Chats")
                .child(Chatid)
                .child("Messages");

        messagesRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                chatList.clear();

                for (DataSnapshot ds : snapshot.getChildren()) {

                    ChatMessageModel model = ds.getValue(ChatMessageModel.class);

                    if (model != null) {
                        chatList.add(model);
                    }
                }

                adapter.notifyDataSetChanged();

                if (!chatList.isEmpty()) {
                    chatRecyclerView.scrollToPosition(chatList.size() - 1);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                EasyChat.WriteLog(error.getMessage());
            }
        });




    }

    boolean isTyping = false;
    private void checkistyping(String Chatid) {
         Handler typingHandler = new Handler();
         long TYPING_TIMEOUT = 1000; // 1 second after last keystroke


        Runnable stopTypingRunnable = new Runnable() {
            @Override
            public void run() {
                isTyping = false;


                Log.d("test","Stoppinf");
                // notify server / UI that user stopped typing
                EasyChat.updatestatus(Chatid,EasyChat.GetUser,isTyping,false);

            }
        };

        messageInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {


                if (s.toString().trim().isEmpty()) {
                    // Show Mic
                    switcherSendMic.setDisplayedChild(0);
                } else {
                    // Show Send
                    switcherSendMic.setDisplayedChild(1);
                }

                if (!isTyping) {
                    isTyping = true;


                    EasyChat.updatestatus(Chatid,EasyChat.GetUser,isTyping,false);

                    // notify server / UI that user started typing
                }

                // reset the timeout every time a new character is typed


                typingHandler.removeCallbacks(stopTypingRunnable);
                typingHandler.postDelayed(stopTypingRunnable, TYPING_TIMEOUT);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }




    private void findviewbyid_() {
        main = findViewById(R.id.main);

// Top Bar
        topBar = findViewById(R.id.topBar);
        btnBack = findViewById(R.id.btnBack);
        UserOnline = findViewById(R.id.Online);
        profileImage = findViewById(R.id.profileImage);
        layoutContactInfo = findViewById(R.id.layoutContactInfo);
        userName = findViewById(R.id.userName);
        userStatus = findViewById(R.id.userStatus);

// Chat Area
        chatRecyclerView = findViewById(R.id.chatRecyclerView);
        fabScrollDown = findViewById(R.id.fabScrollDown);

// Input Bar
        inputBar = findViewById(R.id.inputBar);
        btnEmoji = findViewById(R.id.btnEmoji);
        messageInput = findViewById(R.id.messageInput);
        btnAttach = findViewById(R.id.btnAttach);
        btnCamera = findViewById(R.id.btnCamera);

// Send / Mic
        switcherSendMic = findViewById(R.id.switcherSendMic);
        btnMic = findViewById(R.id.btnMic);
        btnSend = findViewById(R.id.btnSend);

// Recording Bar
        layoutRecordingBar = findViewById(R.id.layoutRecordingBar);
        btnCancelRecord = findViewById(R.id.btnCancelRecord);
        waveformView = findViewById(R.id.waveformView);
        tvRecordTimer = findViewById(R.id.tvRecordTimer);
        viewRecordDot = findViewById(R.id.viewRecordDot);
    }

}
