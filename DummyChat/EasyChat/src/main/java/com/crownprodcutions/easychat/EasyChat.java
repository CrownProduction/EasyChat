package com.crownprodcutions.easychat;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.Timestamp;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class EasyChat {
    public static LinearLayout parentLayout, ChatlistmainLayout;
    public static FirebaseDatabase chatdb;
    public static FirebaseFirestore userdb;
    public static Activity activity;
    public static String PREF_NAME;
    public static String GetUser, UserFcms, Phonenumer, imageurl, UserName;
    public static RecyclerView Chatlist;
    public static ChatListAdapter adapter;
    public static Boolean debugmode;
    public static ArrayList<chatlistmodelclass> chatlistmodelclass;
    public static boolean reciverOnline = false;

    public EasyChat(LinearLayout chatlist, FirebaseDatabase chatdb, FirebaseFirestore userdb, Activity activity) {
        this.parentLayout = chatlist;
        this.chatdb = chatdb;
        this.activity = activity;
        this.userdb = userdb;
        this.PREF_NAME = "EASYCHAT";
        chatlistmodelclass = new ArrayList<>();
    }

    public static void WriteLog(String Msg) {

        if (debugmode) {

            Toast.makeText(activity, Msg, Toast.LENGTH_SHORT).show();
        }
        Log.d("EasyChat", Msg);
    }

    public static void setString(String key, String value) {
        SharedPreferences prefs = activity.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(key, value).apply();
    }

    // Get String
    public static String getString(String key) {
        SharedPreferences prefs = activity.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(key, "");
    }


    public static void createUser(String Name, String ImageUrl, String UserFcm, String UserPhoneNumber) {
        if (userdb == null) {
            WriteLog("database initialization failed");
            return;
        }

        if (!GetUser.isEmpty()) {
            WriteLog("User already logged in: " + GetUser);
        } else {
            userdb.collection("EasyChat")
                    .document(UserPhoneNumber)
                    .get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            // User already exists in Firestore
                            setString("UserInfo", UserPhoneNumber);
                            UserFcms = documentSnapshot.getString("FCM_TOKEN");
                            UserName = documentSnapshot.getString("NAME");
                            Phonenumer = documentSnapshot.getString("PHONE_NUMBER");
                            imageurl = documentSnapshot.getString("IMAGE_URL");
                            WriteLog("Existing user found");
                        } else {

                            // Create new user
                            Map<String, Object> user = new HashMap<>();
                            user.put("NAME", Name);
                            user.put("IMAGE_URL", ImageUrl);
                            user.put("FCM_TOKEN", UserFcm);
                            user.put("PHONE_NUMBER", UserPhoneNumber);

                            userdb.collection("EasyChat")
                                    .document(UserPhoneNumber)
                                    .set(user)
                                    .addOnSuccessListener(unused -> {
                                        setString("UserInfo", UserPhoneNumber);
                                        WriteLog("New user created");
                                    });
                        }

                    });
        }

    }

    public static void setonline(String UserID, boolean online) {


        chatdb.getReference("Chats")
                .get()
                .addOnSuccessListener(snapshot -> {

                    for (DataSnapshot ds : snapshot.getChildren()) {

                        String sender = ds.child("senderid").getValue(String.class);
                        String receiver = ds.child("reciverid").getValue(String.class);



                        if (sender.equals(UserID)) {

                            ds.getRef().child("useronline").setValue(online);
                        }
                        if (receiver.equals(UserID)) {

                            ds.getRef().child("reciveronlne").setValue(online);
                        }

                    }
                });

    }

    public static void updatestatus(String chatId, String senderId, boolean istyping,
                                    boolean isrecording) {
        DatabaseReference chatRef = EasyChat.chatdb
                .getReference("Chats")
                .child(chatId);

        HashMap<String, Object> updates = new HashMap<>();
        if (!GetUser.equals(senderId)) {

            updates.put("recivertyping", istyping);
            updates.put("reciveronlne", true);
            updates.put("reciverrecording", isrecording);


        } else {

            updates.put("usertyping", istyping);
            updates.put("useronline", true);
            updates.put("userrecording", isrecording);

        }

        chatRef.updateChildren(updates)
                .addOnSuccessListener(unused -> {
                    EasyChat.WriteLog("CHAT  " + "Chat updated");
                })
                .addOnFailureListener(e -> {
                    EasyChat.WriteLog("CHAT " + e.getMessage());
                });
    }

    public static void sendmsg(String chatId, String senderId,
                               String receiverId, String message, String MsgType
            , @Nullable String fileUrl, @Nullable String thumbUrl, EditText txt,@Nullable String Filename,@Nullable String Filesize) {


        DatabaseReference chatRef = EasyChat.chatdb
                .getReference("Chats")
                .child(chatId).child("Messages");

        String messageId = chatRef.push().getKey();

        ChatMessageModel model = new ChatMessageModel(
                messageId,
                chatId,
                senderId,
                receiverId,
                message,
                MsgType,
                fileUrl,
                thumbUrl,
                System.currentTimeMillis(),
                "SENT",
                false,
                false,
                false,
                "",
                "",
                "",Filename,Filesize
        );

        chatRef.child(messageId).setValue(model);

        chatRef = EasyChat.chatdb
                .getReference("Chats")
                .child(chatId);

        HashMap<String, Object> updates = new HashMap<>();

        updates.put("lastMessage", message);
        updates.put("lastMessageType", MsgType);
        updates.put("lastMessageBy", senderId);
        updates.put("lastMessageStatus", "SENT");
        updates.put("lastMessageTime", String.valueOf(System.currentTimeMillis()));
        updates.put("lastupdate", System.currentTimeMillis());

        chatRef.updateChildren(updates)
                .addOnSuccessListener(unused -> {
                    EasyChat.WriteLog("CHAT  " + "Chat updated");
                    txt.setText("");
                })
                .addOnFailureListener(e -> {
                    EasyChat.WriteLog("CHAT " + e.getMessage());
                });
    }
    public static void createNewChat(String chatId,
                                     String senderId,
                                     String receiverId,
                                     String senderName,
                                     String receiverName,
                                     String senderImage,
                                     String receiverImage, String MsgType) {

        if (!MsgType.equals("TEXT") &&
                !MsgType.equals("Audio") &&
                !MsgType.equals("LINK") &&
                !MsgType.equals("IMAGE") &&
                !MsgType.equals("VIDEO")) {
            WriteLog("INVALID MSG TYPE");
            return;
            // MsgType is NOT any of the above
        }


        DatabaseReference chatRef = chatdb
                .getReference("Chats")
                .child(chatId);


        chatRef.get().addOnSuccessListener(snapshot -> {

            // Chat already exists
            if (snapshot.exists()) {
                return;
            }

            chatlistmodelclass chat = new chatlistmodelclass();

            chat.setChatId(chatId);

            chat.setSenderid(senderId);
            chat.setReciverid(receiverId);

            chat.setUsername(senderName);
            chat.setRecivername(receiverName);

            chat.setSenderimage(senderImage);
            chat.setReciverimage(receiverImage);

            chat.setLastMessage("");
            chat.setLastMessageType(MsgType);
            chat.setLastMessageBy("");
            chat.setLastMessageTime(String.valueOf(System.currentTimeMillis()));
            chat.setLastMessageStatus("");

            chat.setUserunread(0);
            chat.setReciverunred(0);

            chat.setUseronline(false);
            chat.setReciveronlne(false);

            chat.setUsertyping(false);
            chat.setRecivertyping(false);

            chat.setUserrecording(false);
            chat.setReciverrecording(false);
            long now = System.currentTimeMillis();

            chat.setCreateddate(now);

            chat.setLastupdate(now);

            chatRef.setValue(chat);

        });
    }

    public static void loadchat() {

        adapter = new ChatListAdapter(activity, chatlistmodelclass);

        Chatlist.setLayoutManager(new LinearLayoutManager(activity));
        Chatlist.setAdapter(adapter);

        DatabaseReference ref = chatdb.getReference("Chats");

        ref.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                chatlistmodelclass.clear();

                for (DataSnapshot ds : snapshot.getChildren()) {

                    chatlistmodelclass model =
                            ds.getValue(chatlistmodelclass.class);

                    if (model != null) {
                        chatlistmodelclass.add(model);


                    }

                }

                Collections.sort(chatlistmodelclass, (o1, o2) ->
                        Long.compare(
                                Long.parseLong(o2.getLastMessageTime()),
                                Long.parseLong(o1.getLastMessageTime())
                        ));

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    public static void checkreciveronline(String chatid) {
        chatdb.getReference()
                .child("Chats")
                .child(chatid)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        String senderId = snapshot.child("senderid").getValue(String.class);
                        String receiverId = snapshot.child("reciverid").getValue(String.class);
                        if (senderId.equals(EasyChat.GetUser)) {
                            if (chatactivity.userStatus == null) {
                                return;
                            }


                            if (snapshot.child("reciveronlne").getValue(boolean.class)) {
                                chatactivity.userStatus.setText("Online");
                                chatactivity.UserOnline.setVisibility(VISIBLE);
                                chatactivity.userStatus.setVisibility(VISIBLE);
                            }else{
                                chatactivity.UserOnline.setVisibility(GONE);
                                chatactivity.userStatus.setVisibility(GONE);
                            }
                            if (snapshot.child("recivertyping").getValue(boolean.class)) {
                                chatactivity.userStatus.setText("Typing...");
                            }
                            if (snapshot.child("reciverrecording").getValue(boolean.class)) {
                                chatactivity.userStatus.setText("Recording...");
                            }

                        }

                        if (receiverId.equals(EasyChat.GetUser)) {
                            if (snapshot.child("useronline").getValue(boolean.class)) {
                                chatactivity.userStatus.setText("Online");
                                chatactivity.UserOnline.setVisibility(VISIBLE);
                                chatactivity.userStatus.setVisibility(VISIBLE);
                            }else{

                                chatactivity.UserOnline.setVisibility(GONE);
                                chatactivity.userStatus.setVisibility(GONE);
                            }
                            if (snapshot.child("usertyping").getValue(boolean.class)) {
                                chatactivity.userStatus.setText("Typing...");

                                chatactivity.UserOnline.setVisibility(VISIBLE);
                                chatactivity.userStatus.setVisibility(VISIBLE);
                            }
                            if (snapshot.child("userrecording").getValue(boolean.class)) {
                                chatactivity.userStatus.setText("Recording...");

                                chatactivity.UserOnline.setVisibility(VISIBLE);
                                chatactivity.userStatus.setVisibility(VISIBLE);
                            }
                        }

                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });


    }

    public static boolean initialization() {
        parentLayout.removeAllViews();
        View view = LayoutInflater.from(activity).inflate(R.layout.mainchatlist,
                parentLayout, false);
        ChatlistmainLayout = view.findViewById(R.id.main);
        Chatlist = view.findViewById(R.id.Chatlist);
        parentLayout.addView(view);

        GetUser = EasyChat.getString("UserInfo");
        if (GetUser.isEmpty() || GetUser.equals("")){
            return  false;
        }else{
            WriteLog(GetUser  +" Current User");
            return  true;
        }
    }

    public static void ChatListtheme(String HEXCOLOR) {
        ChatlistmainLayout.setBackgroundColor(Color.parseColor(HEXCOLOR));
    }


    public EasyChat() {
    }
}
