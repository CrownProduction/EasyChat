package com.crownprodcutions.easychat;



public class chatlistmodelclass {

    private String chatId, senderid, reciverid, username, recivername, senderimage, reciverimage,
            lastMessage, lastMessageType, lastMessageBy, lastMessageTime, lastMessageStatus;

    private int userunread, reciverunred;


    private boolean useronline, reciveronlne, usertyping, recivertyping, userrecording,reciverrecording;
    private
    long  createddate, Lastupdate;

    public String getChatId() {
        return chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public String getSenderid() {
        return senderid;
    }

    public void setSenderid(String senderid) {
        this.senderid = senderid;
    }

    public String getReciverid() {
        return reciverid;
    }

    public void setReciverid(String reciverid) {
        this.reciverid = reciverid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRecivername() {
        return recivername;
    }

    public void setRecivername(String recivername) {
        this.recivername = recivername;
    }

    public String getSenderimage() {
        return senderimage;
    }

    public void setSenderimage(String senderimage) {
        this.senderimage = senderimage;
    }

    public String getReciverimage() {
        return reciverimage;
    }

    public void setReciverimage(String reciverimage) {
        this.reciverimage = reciverimage;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public void setLastMessage(String lastMessage) {
        this.lastMessage = lastMessage;
    }

    public String getLastMessageType() {
        return lastMessageType;
    }

    public void setLastMessageType(String lastMessageType) {
        this.lastMessageType = lastMessageType;
    }

    public String getLastMessageBy() {
        return lastMessageBy;
    }

    public void setLastMessageBy(String lastMessageBy) {
        this.lastMessageBy = lastMessageBy;
    }

    public String getLastMessageTime() {
        return lastMessageTime;
    }

    public void setLastMessageTime(String lastMessageTime) {
        this.lastMessageTime = lastMessageTime;
    }

    public String getLastMessageStatus() {
        return lastMessageStatus;
    }

    public void setLastMessageStatus(String lastMessageStatus) {
        this.lastMessageStatus = lastMessageStatus;
    }

    public int getUserunread() {
        return userunread;
    }

    public void setUserunread(int userunread) {
        this.userunread = userunread;
    }

    public int getReciverunred() {
        return reciverunred;
    }

    public void setReciverunred(int reciverunred) {
        this.reciverunred = reciverunred;
    }

    public boolean isUseronline() {
        return useronline;
    }

    public void setUseronline(boolean useronline) {
        this.useronline = useronline;
    }

    public boolean isReciveronlne() {
        return reciveronlne;
    }

    public void setReciveronlne(boolean reciveronlne) {
        this.reciveronlne = reciveronlne;
    }

    public boolean isUsertyping() {
        return usertyping;
    }

    public void setUsertyping(boolean usertyping) {
        this.usertyping = usertyping;
    }

    public boolean isRecivertyping() {
        return recivertyping;
    }

    public void setRecivertyping(boolean recivertyping) {
        this.recivertyping = recivertyping;
    }

    public boolean isUserrecording() {
        return userrecording;
    }

    public void setUserrecording(boolean userrecording) {
        this.userrecording = userrecording;
    }

    public boolean isReciverrecording() {
        return reciverrecording;
    }

    public void setReciverrecording(boolean reciverrecording) {
        this.reciverrecording = reciverrecording;
    }

    public long getCreateddate() {
        return createddate;
    }

    public void setCreateddate(long createddate) {
        this.createddate = createddate;
    }

    public long getLastupdate() {
        return Lastupdate;
    }

    public void setLastupdate(long lastupdate) {
        Lastupdate = lastupdate;
    }

    public chatlistmodelclass(String chatId, String senderid, String reciverid, String username, String recivername, String senderimage, String reciverimage, String lastMessage, String lastMessageType, String lastMessageBy, String lastMessageTime, String lastMessageStatus, int userunread, int reciverunred, boolean useronline, boolean reciveronlne, boolean usertyping, boolean recivertyping, boolean userrecording, boolean reciverrecording, long createddate, long lastupdate) {
        this.chatId = chatId;
        this.senderid = senderid;
        this.reciverid = reciverid;
        this.username = username;
        this.recivername = recivername;
        this.senderimage = senderimage;
        this.reciverimage = reciverimage;
        this.lastMessage = lastMessage;
        this.lastMessageType = lastMessageType;
        this.lastMessageBy = lastMessageBy;
        this.lastMessageTime = lastMessageTime;
        this.lastMessageStatus = lastMessageStatus;
        this.userunread = userunread;
        this.reciverunred = reciverunred;
        this.useronline = useronline;
        this.reciveronlne = reciveronlne;
        this.usertyping = usertyping;
        this.recivertyping = recivertyping;
        this.userrecording = userrecording;
        this.reciverrecording = reciverrecording;
        this.createddate = createddate;
        Lastupdate = lastupdate;
    }

    public chatlistmodelclass() {
    }
}
