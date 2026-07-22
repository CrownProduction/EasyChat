package com.crownprodcutions.easychat;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import de.hdodenhof.circleimageview.CircleImageView;

public class ChatlistViewHolder extends RecyclerView.ViewHolder {
    CircleImageView imgProfile;
    TextView txtName, txtLastMessage, txtTime, txtUnread;
    ImageView imgStatus;
    ConstraintLayout mainlayout;


    public ChatlistViewHolder(@NonNull View itemView) {
        super(itemView);
        imgProfile = itemView.findViewById(R.id.imgProfile);
        mainlayout = itemView.findViewById(R.id.mainlayout);
        txtName = itemView.findViewById(R.id.txtName);
        txtLastMessage = itemView.findViewById(R.id.txtLastMessage);
        txtTime = itemView.findViewById(R.id.txtTime);
        txtUnread = itemView.findViewById(R.id.txtUnread);
        imgStatus = itemView.findViewById(R.id.imgStatus);
    }
}
