# EasyChat – Android Firebase Chat SDK

> **A lightweight Android Chat SDK for Firebase that lets you integrate a modern real-time messaging system into your Android application with just a few lines of code.**

EasyChat is an **Android Chat Library** built for **Java** and **Kotlin** that provides complete real-time chat functionality using **Firebase Realtime Database** and **Cloud Firestore**.

Whether you're building a social app, marketplace, e-commerce app, school management system, customer support app, or community platform, EasyChat helps you integrate a production-ready chat system in minutes.

---

## ✨ Features

- 💬 Real-time messaging
- 👤 Automatic user registration
- 📋 Chat list
- 🟢 Online / Offline status
- ⌨️ Typing status
- ☁️ Firebase Realtime Database support
- 📄 Cloud Firestore support
- 🔔 Firebase Cloud Messaging (FCM) ready
- 🎨 Customizable chat list theme
- 🐞 Debug mode (Toast + Logcat)
- ⚡ Easy integration
- 📱 Java & Kotlin compatible

---

## 🚀 Why EasyChat?

Building a chat system from scratch requires:

- User management
- Database design
- Real-time synchronization
- Online status
- Chat list
- UI development
- Firebase integration

EasyChat provides all of these out of the box, allowing you to focus on building your app instead of reinventing chat.

---

# 📦 Requirements

- Android Studio
- Java or Kotlin
- Minimum SDK 28+
- Firebase Authentication
- Firebase Realtime Database
- Cloud Firestore

> **Important**
>
> EasyChat requires **both Firebase Realtime Database and Cloud Firestore**.

---

# 📥 Installation

Add JitPack to your **settings.gradle**

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```

Add the dependency.

```gradle
dependencies {
    implementation 'com.github.CrownProduction:EasyChat:1.0.0'
}
```

---

# ⚙️ Initialization

The parent layout **must** be a `LinearLayout`.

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

---

# 🐞 Debug Mode

Enable debugging.

```java
EasyChat.debugmode = true;
```

Debug mode shows:

- Toast messages
- Logcat information
- Error messages

Disable before publishing your app.

```java
EasyChat.debugmode = false;
```

---

# 👤 Register User

Call this immediately after Firebase Authentication succeeds.

```java
EasyChat.createUser(
        Name,
        ImageUrl,
        UserFcm,
        UserPhoneNumber
);
```

---

# ✅ Check Initialization

```java
boolean initialized = EasyChat.initialization();

if (initialized) {
    EasyChat.loadchat();
}
```

---

# 💬 Load Chat List

```java
EasyChat.loadchat();
```

---

# 🟢 Online Status

Set the user online.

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

# ➕ Create a New Chat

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

# 🎨 Customize Chat List

```java
EasyChat.ChatListtheme("#FFFFFF");
```

Example:

```java
EasyChat.ChatListtheme("#FFFFF0");
```

---

# 📱 Complete Example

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

boolean initialized = EasyChat.initialization();

if (initialized) {

    EasyChat.loadchat();

    EasyChat.setonline(
            EasyChat.GetUser,
            true
    );

    EasyChat.ChatListtheme("#FFFFFF");
}
```

---

# ☁️ Firebase Architecture

## Firebase Realtime Database

Used for:

- Messages
- Online status
- Typing status
- Instant synchronization

## Cloud Firestore

Used for:

- User profiles
- Chat list
- Chat metadata

---

# 🔄 Typical Flow

```text
Firebase Authentication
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
Set User Online
        │
        ▼
Create New Chat
        │
        ▼
Start Messaging
```

---

# 📚 API Reference

| Method | Description |
|---------|-------------|
| `createUser()` | Register current user |
| `initialization()` | Check whether the user already exists |
| `loadchat()` | Load chat list |
| `setonline()` | Update online/offline status |
| `createNewChat()` | Create a new conversation |
| `ChatListtheme()` | Change chat list background color |

---

# 📸 Screenshots

will be added later on
---

# 🛣️ Roadmap

- ✅ Real-time messaging
- ✅ Chat list
- ✅ Online status
- 🔜 Image messages
- 🔜 Voice messages
- 🔜 Read receipts
- 🔜 Message reactions
- 🔜 Group chat
- 🔜 End-to-End Encryption

---
---

# 📋 Feature Status

## ✅ Working Features

| Feature | Status |
|---------|:------:|
| 👤 User Registration | ✅ |
| 📋 Chat List | ✅ |
| 💬 Send Messages | ✅ |
| 📥 Receive Messages | ✅ |
| 🟢 Online / Offline Status | ✅ |
| 😊 Emoji Support | ✅ |
| ⌨️ Typing Indicator | ✅ |
| 🎙️ Recording Indicator | ✅ |
| 🔴 Unread Message Indicator | ✅ |

---

## 🚧 Coming Soon

The following features are planned for future releases and are **not yet available**.

| Feature | Status |
|---------|:------:|
| 📎 File Attachments | ❌ |
| 🎤 Voice Messages | ❌ |
| 🖼️ Image Messages | ❌ |
| 🔗 Link Preview Messages | ❌ |
| 📄 PDF Sharing | ❌ |

---

> **Note**
>
> EasyChat is actively under development. More features and improvements will be added in upcoming releases.

---

# 🔒 Privacy Policy

EasyChat is a client-side Android library and **does not collect, store, process, or transmit any user data to the EasyChat developers or any EasyChat-owned servers.**

## Data Storage

All chat data, user information, and related content are stored **only in your own Firebase project**, including:

- Firebase Realtime Database
- Cloud Firestore
- Firebase Authentication (if used)
- Firebase Cloud Messaging (FCM) (if configured)

EasyChat simply provides an interface for your application to communicate with your Firebase services.

## No Data Collection

EasyChat does **not**:

- Collect personal information
- Store chat messages
- Store user profiles
- Store phone numbers
- Store email addresses
- Store images or media
- Access your Firebase project outside of your application's configuration
- Send analytics to EasyChat developers
- Track user activity
- Share any information with third parties

## Your Responsibility

As the application developer, you are solely responsible for:

- Your Firebase Security Rules
- User authentication
- Database permissions
- Compliance with applicable privacy laws and regulations (such as GDPR, CCPA, or other local laws)

## Third-Party Services

EasyChat depends on Firebase services provided by Google. The collection, processing, and storage of data by Firebase are governed by Google's own Privacy Policy and Terms of Service.

## Changes

This privacy policy may be updated in future releases. Any changes will be published in this repository.

---

# 🤝 Contributing

Contributions are welcome.

If you find a bug or have a feature request, please open a GitHub Issue before submitting a Pull Request.

---

# 📄 License

MIT License

---

# 💖 Support

If this project helps you, please consider giving it a ⭐ on GitHub.

Bug reports, feature requests, and contributions are always welcome.

---

**Keywords:** Android Chat SDK, Android Chat Library, Firebase Chat, Firebase Messaging, Firestore Chat, Realtime Chat, Android Messaging SDK, Java Chat Library, Kotlin Chat SDK, Open Source Android Chat Library.
