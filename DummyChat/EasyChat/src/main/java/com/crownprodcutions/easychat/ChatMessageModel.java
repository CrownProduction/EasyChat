package com.crownprodcutions.easychat;

public class ChatMessageModel {
    private String messageId;
    private String chatId;

    private String senderId;
    private String receiverId;

    private String message;
    private String messageType;      // TEXT, IMAGE, VIDEO, PDF, AUDIO

    private String fileUrl;
    private String thumbUrl;

    private long messageTime;

    private String status;           // SENT, DELIVERED, SEEN

    private boolean edited;
    private boolean deleted;

    private boolean replyMessage;

    private String replyMessageId;
    private String replyText;
    private String replySenderId;

    private String Filename,Filesize;

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getChatId() {
        return chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public String getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(String receiverId) {
        this.receiverId = receiverId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getThumbUrl() {
        return thumbUrl;
    }

    public void setThumbUrl(String thumbUrl) {
        this.thumbUrl = thumbUrl;
    }

    public long getMessageTime() {
        return messageTime;
    }

    public void setMessageTime(long messageTime) {
        this.messageTime = messageTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isEdited() {
        return edited;
    }

    public void setEdited(boolean edited) {
        this.edited = edited;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public boolean isReplyMessage() {
        return replyMessage;
    }

    public void setReplyMessage(boolean replyMessage) {
        this.replyMessage = replyMessage;
    }

    public String getReplyMessageId() {
        return replyMessageId;
    }

    public void setReplyMessageId(String replyMessageId) {
        this.replyMessageId = replyMessageId;
    }

    public String getReplyText() {
        return replyText;
    }

    public void setReplyText(String replyText) {
        this.replyText = replyText;
    }

    public String getReplySenderId() {
        return replySenderId;
    }

    public void setReplySenderId(String replySenderId) {
        this.replySenderId = replySenderId;
    }

    public String getFilename() {
        return Filename;
    }

    public void setFilename(String filename) {
        Filename = filename;
    }

    public String getFilesize() {
        return Filesize;
    }

    public void setFilesize(String filesize) {
        Filesize = filesize;
    }

    public ChatMessageModel(String messageId, String chatId, String senderId, String receiverId, String message, String messageType, String fileUrl, String thumbUrl, long messageTime, String status, boolean edited, boolean deleted, boolean replyMessage, String replyMessageId, String replyText, String replySenderId, String filename, String filesize) {
        this.messageId = messageId;
        this.chatId = chatId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.message = message;
        this.messageType = messageType;
        this.fileUrl = fileUrl;
        this.thumbUrl = thumbUrl;
        this.messageTime = messageTime;
        this.status = status;
        this.edited = edited;
        this.deleted = deleted;
        this.replyMessage = replyMessage;
        this.replyMessageId = replyMessageId;
        this.replyText = replyText;
        this.replySenderId = replySenderId;
        Filename = filename;
        Filesize = filesize;
    }

    public ChatMessageModel() {
    }
}
