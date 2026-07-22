package com.crownprodcutions.easychat;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder>  {

    public static final int VIEW_TYPE_IN = 1;
    public static final int VIEW_TYPE_OUT = 2;

    private Context context;
    private ArrayList<ChatMessageModel> chatList;
    private  String Myuid;

    public ChatAdapter(Context context, ArrayList<ChatMessageModel> chatList,String Myuid) {
        this.context = context;
        this.chatList = chatList;
        this.Myuid = Myuid;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        if (viewType == VIEW_TYPE_OUT) {
            View view = inflater.inflate(R.layout.item_chat_out, parent, false);
            return new OutMessageHolder(view);
        } else {
            View view = inflater.inflate(R.layout.chatinmsg, parent, false);
            return new InMessageHolder(view);
        }
    }
    public static class InMessageHolder extends RecyclerView.ViewHolder {

        // Main Layouts
        LinearLayout chatBubble;
        FrameLayout layoutImage;
        LinearLayout layoutPdf;
        LinearLayout layoutAudio;

        // Text Message
        TextView txtMessage;

        // Image Message
        ImageView imgMessage;
        ProgressBar progressImage;
        ImageButton btnDownloadImage;

        // PDF Message
        TextView txtPdfName, txtPdfSize;
        ProgressBar progressPdf;
        ImageButton btnDownloadPdf;

        // Audio Message
        ImageButton btnPlay;
        SeekBar audioSeek;
        TextView txtDuration;
        ProgressBar progressAudio;
        ImageButton btnDownloadAudio;

        // Time & Status
        TextView txtTime;
        ImageView imgStatus;
        public InMessageHolder(@NonNull View itemView) {
            super(itemView);

             txtMessage = itemView.findViewById(R.id.txtMessage);
            txtTime = itemView.findViewById(R.id.txtTime);
            imgStatus = itemView.findViewById(R.id.imgStatus);
            chatBubble = itemView.findViewById(R.id.chatBubble);
            layoutImage = itemView.findViewById(R.id.layoutImage);
            layoutPdf = itemView.findViewById(R.id.layoutPdf);
            layoutAudio = itemView.findViewById(R.id.layoutAudio);

            // Text Message
            txtMessage = itemView.findViewById(R.id.txtMessage);

            // Image Message
            imgMessage = itemView.findViewById(R.id.imgMessage);
            progressImage = itemView.findViewById(R.id.progressImage);
            btnDownloadImage = itemView.findViewById(R.id.btnDownloadImage);

            // PDF Message
            txtPdfName = itemView.findViewById(R.id.txtPdfName);
            txtPdfSize = itemView.findViewById(R.id.txtPdfSize);
            progressPdf = itemView.findViewById(R.id.progressPdf);
            btnDownloadPdf = itemView.findViewById(R.id.btnDownloadPdf);

            // Audio Message
            btnPlay = itemView.findViewById(R.id.btnPlay);
            audioSeek = itemView.findViewById(R.id.audioSeek);
            txtDuration = itemView.findViewById(R.id.txtDuration);
            progressAudio = itemView.findViewById(R.id.progressAudio);
            btnDownloadAudio = itemView.findViewById(R.id.btnDownloadAudio);

            // Time & Status
            txtTime = itemView.findViewById(R.id.txtTime);
            imgStatus = itemView.findViewById(R.id.imgStatus);
        }
    }

    // Outgoing Message ViewHolder
    public static class OutMessageHolder extends RecyclerView.ViewHolder {

        // Main Layouts
        LinearLayout chatBubble;
        FrameLayout layoutImage;
        LinearLayout layoutPdf;
        LinearLayout layoutAudio;

        // Text Message
        TextView txtMessage;

        // Image Message
        ImageView imgMessage;
        ProgressBar progressImage;
        ImageButton btnDownloadImage;

        // PDF Message
        TextView txtPdfName;
        TextView txtPdfSize;
        ProgressBar progressPdf;
        ImageButton btnDownloadPdf;

        // Audio Message
        ImageButton btnPlay;
        SeekBar audioSeek;
        TextView txtDuration;
        ProgressBar progressAudio;
        ImageButton btnDownloadAudio;

        // Time & Status
        TextView txtTime;
        ImageView imgStatus;

        public OutMessageHolder(@NonNull View itemView) {
            super(itemView);
            chatBubble = itemView.findViewById(R.id.chatBubble);
            layoutImage = itemView.findViewById(R.id.layoutImage);
            layoutPdf = itemView.findViewById(R.id.layoutPdf);
            layoutAudio = itemView.findViewById(R.id.layoutAudio);

            // Text Message
            txtMessage = itemView.findViewById(R.id.txtMessage);

            // Image Message
            imgMessage = itemView.findViewById(R.id.imgMessage);
            progressImage = itemView.findViewById(R.id.progressImage);
            btnDownloadImage = itemView.findViewById(R.id.btnDownloadImage);

            // PDF Message
            txtPdfName = itemView.findViewById(R.id.txtPdfName);
            txtPdfSize = itemView.findViewById(R.id.txtPdfSize);
            progressPdf = itemView.findViewById(R.id.progressPdf);
            btnDownloadPdf = itemView.findViewById(R.id.btnDownloadPdf);

            // Audio Message
            btnPlay = itemView.findViewById(R.id.btnPlay);
            audioSeek = itemView.findViewById(R.id.audioSeek);
            txtDuration = itemView.findViewById(R.id.txtDuration);
            progressAudio = itemView.findViewById(R.id.progressAudio);
            btnDownloadAudio = itemView.findViewById(R.id.btnDownloadAudio);

            // Time & Status
            txtTime = itemView.findViewById(R.id.txtTime);
            imgStatus = itemView.findViewById(R.id.imgStatus);
        }
    }
    @Override
    public int getItemViewType(int position) {

        ChatMessageModel model = chatList.get(position);

        Log.d(   "CHAT" ,model.getReceiverId() + ">>>>" + model.getSenderId());

        if (!model.getSenderId().equals(EasyChat.GetUser)) {
            return VIEW_TYPE_IN;
        } else {
            return VIEW_TYPE_OUT;
        }
    }
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ChatMessageModel model = chatList.get(position);

        if (holder instanceof InMessageHolder) {
            InMessageHolder h = (InMessageHolder) holder;

            h.txtMessage.setVisibility(View.GONE);
            h.layoutImage.setVisibility(View.GONE);
            h.layoutPdf.setVisibility(View.GONE);
            h.layoutAudio.setVisibility(View.GONE);

            h.txtMessage.setText(model.getMessage());
            h.txtTime.setText(model.getMessageTime() + "");
            switch (model.getMessageType().toUpperCase())
            {

                case "TEXT":
                    h.txtMessage.setVisibility(View.VISIBLE);
                    h.txtMessage.setText(model.getMessage());
                    break;
                case "IMAGE":
                    h.layoutImage.setVisibility(View.VISIBLE);
                     Glide.with(context).load(model.getFileUrl()).into(h.imgMessage);
                    break;
                case "PDF":
                    h.layoutPdf.setVisibility(View.VISIBLE);
                    h.txtPdfName.setText(model.getFilename());
                    h.txtPdfSize.setText(model.getFilesize());
                case "AUDIO":
                    h.layoutAudio.setVisibility(View.VISIBLE);
                    break;
            }

        }

        if (holder instanceof OutMessageHolder) {


            OutMessageHolder h = (OutMessageHolder) holder;

            h.txtMessage.setVisibility(View.GONE);
            h.layoutImage.setVisibility(View.GONE);
            h.layoutPdf.setVisibility(View.GONE);
            h.layoutAudio.setVisibility(View.GONE);

            h.txtMessage.setText(model.getMessage());
            h.txtTime.setText(model.getMessageTime() + "");
            switch (model.getMessageType().toUpperCase())
            {

                case "TEXT":
                    h.txtMessage.setVisibility(View.VISIBLE);
                    h.txtMessage.setText(model.getMessage());
                    break;
                case "IMAGE":
                    h.layoutImage.setVisibility(View.VISIBLE);
                    Glide.with(context).load(model.getFileUrl()).into(h.imgMessage);
                    break;
                case "PDF":
                    h.layoutPdf.setVisibility(View.VISIBLE);
                    h.txtPdfName.setText(model.getFilename());
                    h.txtPdfSize.setText(model.getFilesize());
                case "AUDIO":
                    h.layoutAudio.setVisibility(View.VISIBLE);
                    break;
            }



        }



    }

    @Override
    public int getItemCount() {
        return chatList.size();
    }
}
