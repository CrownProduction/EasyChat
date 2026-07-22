# EasyChat

**EasyChat** is an Android Firebase Chat Library that makes it easy to add a modern real-time chat system to your Android application with just a few lines of code.

It provides chat list management, user registration, online/offline status, and Firebase synchronization while using both **Firebase Realtime Database** and **Cloud Firestore**.

---

## ✨ Features

- 💬 Real-time messaging
- 👤 Automatic user registration
- 📋 Chat list
- 🟢 Online / Offline status
- ☁️ Firebase Realtime Database support
- 📄 Firebase Firestore support
- 🎨 Customizable chat list background
- 🐞 Debug mode (Toast + Logcat)

---

## 📦 Requirements

- Android Studio
- Java
- Minimum SDK 28+
- Firebase Authentication
- Firebase Realtime Database
- Firebase Firestore

> **Important**
>
> EasyChat requires **both Firebase Realtime Database and Cloud Firestore**.

---

# Installation

Add the dependency to your app module.

```gradle
implementation 'com.github.CrownProduction:EasyChat:1.0.0'
```

---

# Initialization

The parent layout that displays the chat list **must be a `LinearLayout`**.

```java
LinearLayout parentLayout = findViewById(R.id.parentLayout);

EasyChat easyChat = new EasyChat(
        parentLayout,
        chatdatabase,
        ChatAppfirestore,
        this
);

EasyChat.debugmode = true;
```

### Debug Mode

```java
EasyChat.debugmode = true;
```

Debug mode enables:

- Toast messages
- Console logs
- Error information

Disable it in production:

```java
EasyChat.debugmode = false;
```

---

# Create User

After the user logs in, register the user with EasyChat.

```java
EasyChat.createUser(
        Name,
        ImageUrl,
        UserFcm,
        UserPhoneNumber
);
```

---

# Check Initialization

Check whether the current Firebase user has already been registered.

```java
boolean status = EasyChat.initialization();

if (status) {
    // User already exists
}
```

---

# Load Chat List

```java
EasyChat.loadchat();
```

---

# Online Status

Set the current user online.

```java
EasyChat.setonline(
        EasyChat.GetUser,
        true
);
```

Set the user offline.

```java
EasyChat.setonline(
        EasyChat.GetUser,
        false
);
```

---

# Create a New Chat

```java
EasyChat.createNewChat(
        chatId,
        senderId,
        receiverId,
        senderName,
        receiverName,
        senderImage,
        receiverImage,
        MsgType
);
```

---

# Chat List Theme

Customize the background color of the chat list.

```java
EasyChat.ChatListtheme("#FFFFF0");
```

Example:

```java
EasyChat.ChatListtheme("#FFFFFF");
```

---

# Complete Example

```java
LinearLayout parentLayout = findViewById(R.id.parentLayout);

EasyChat easyChat = new EasyChat(
        parentLayout,
        chatdatabase,
        ChatAppfirestore,
        this
);

EasyChat.debugmode = true;

EasyChat.createUser(
        Name,
        ImageUrl,
        UserFcm,
        UserPhoneNumber
);

boolean status = EasyChat.initialization();

if (status) {

    EasyChat.loadchat();

    EasyChat.setonline(
            EasyChat.GetUser,
            true
    );

    EasyChat.ChatListtheme("#FFFFF0");
}
```

---

# Firebase Usage

EasyChat uses both Firebase databases.

### Firebase Realtime Database

Used for:

- Messages
- Online status
- Typing status
- Real-time updates

### Cloud Firestore

Used for:

- User information
- Chat list
- Chat metadata

---

# Typical Flow

```
Firebase Login
      │
      ▼
Initialize EasyChat
      │
      ▼
Create User
      │
      ▼
Initialization()
      │
      ▼
Load Chat List
      │
      ▼
Set Online
      │
      ▼
Create New Chat
      │
      ▼
Start Messaging
```

---

# Notes

- Parent layout **must** be a `LinearLayout`.
- Firebase Authentication should already be completed before using EasyChat.
- Call `createUser()` after a successful login.
- Enable `debugmode` during development for easier debugging.
- Disable `debugmode` before releasing your app.

---

# License

MIT License.

# Contact Us // Help
Whatsapp 00923356105927 




