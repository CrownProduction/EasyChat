package com.crownprodcutions.easychat;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ChatListAdapter extends RecyclerView.Adapter<ChatlistViewHolder> {
    Context context;
    ArrayList<chatlistmodelclass> list;
    public static String Chatid;

    @NonNull
    @Override
    public ChatlistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.layoutchatlistitem, parent, false);

        return new ChatlistViewHolder(view);

    }

    public ChatListAdapter(Context context, ArrayList<chatlistmodelclass> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public void onBindViewHolder(@NonNull ChatlistViewHolder holder, int position) {


        chatlistmodelclass model = list.get(position);
        String myPhone = EasyChat.GetUser;




        String chatName;
        String chatImage;
        int unread;

        if (myPhone.equals(model.getSenderid())) {

            // I am sender -> show receiver
            chatName = model.getRecivername();
            chatImage = model.getReciverimage();
            unread = model.getReciverunred();

        } else {

            // I am receiver -> show sender
            chatName = model.getUsername();
            chatImage = model.getSenderimage();
            unread = model.getUserunread();

        }

        holder.txtName.setText(chatName);
        holder.txtLastMessage.setText(model.getLastMessage());

        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        holder.txtTime.setText(
                sdf.format(new Date(Long.parseLong(model.getLastMessageTime())))
        );

        if (unread > 0) {
            holder.txtUnread.setVisibility(View.VISIBLE);
            holder.txtUnread.setText(String.valueOf(unread));
        } else {
            holder.txtUnread.setVisibility(View.GONE);
        }
        EasyChat.WriteLog(chatImage);
        Bitmap avatar = InitialsDrawable.create(chatName, 200);

        if (chatImage == null
                || chatImage.trim().isEmpty()
                || chatImage.equalsIgnoreCase("null")) {

            holder.imgProfile.setImageBitmap(avatar);

        } else {

            Glide.with(context)
                    .load(chatImage)
                    .placeholder(new BitmapDrawable(context.getResources(), avatar))
                    .into(holder.imgProfile);
        }

        holder.mainlayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Chatid = model.getChatId();
                Intent intent = new Intent(context, chatactivity.class);
                intent.putExtra("Chatid", model.getChatId());
                intent.putExtra("Senderid", model.getSenderid());
                intent.putExtra("receiverId", model.getReciverid());
                Bitmap bitmap = ((BitmapDrawable) holder.imgProfile.getDrawable()).getBitmap();


                intent.putExtra("reciverimage", bitmap);



                intent.putExtra("recivername", model.getRecivername());
                context.startActivity(intent);
            }
        });

        if (model.getLastMessageStatus().equals("SENT")) {

            holder.imgStatus.setImageTintList(
                    ColorStateList.valueOf(Color.parseColor("#676767")));
            holder.imgStatus.setImageResource(R.drawable.ic_tick_sgl);
        } else if (model.getLastMessageStatus().equals("DELIVER")) {


            holder.imgStatus.setImageTintList(
                    ColorStateList.valueOf(Color.parseColor("#676767")));
            holder.imgStatus.setImageResource(R.drawable.ic_double_tick);
        } else if (model.getLastMessageStatus().equals("READ")) {
            holder.imgStatus.setImageResource(R.drawable.ic_double_tick);
            holder.imgStatus.setImageTintList(
                    ColorStateList.valueOf(Color.parseColor("#2DF31C"))
            );
        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}


