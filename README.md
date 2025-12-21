# 🔐 Caesar Cipher Pro (Java)

A professional, dark-themed desktop application built with Java Swing to Encrypt and Decrypt messages using the Caesar Cipher algorithm.

## 📝 Description

This application provides a modern graphical interface (GUI) for the classic Caesar Cipher. Instead of running in a command line, users use a secure "Dark Mode" window to type their text, specify a shift key, and click a button to see the result instantly. It features custom graphics and handles both encryption and decryption.

## ✨ Features

* **Professional UI:** Custom dark theme with gold accents and a graphical header.
* **Bidirectional Logic:**
* **Positive Number (e.g., 3):** Encrypts text (Right Shift).
* **Negative Number (e.g., -3):** Decrypts text (Left Shift).


* **Smart Wrapping:** Automatically handles shifts larger than 26.
* **Input Validation:** Prevents errors if non-numeric shift values are entered.
* **Read-Only Output:** Prevents accidental modification of the result.

## 🚀 Getting Started

### Prerequisites

* **Java Development Kit (JDK):** Ensure Java is installed on your system.

### Installation

1. Download the source code `CaesarCipherPro.java`.
2. (Optional) Place a transparent PNG image named `cipher_logo.png` in the same folder to see the custom logo.
3. Compile the code:

```bash
javac CaesarCipherPro.java

```

### Usage

Run the application with:

```bash
java CaesarCipherPro

```

**How to use:**

1. **Enter Message:** Type any text in the top "Secure Input" box.
2. **Enter Shift:** Type a number in the second box.
* Use `5` to hide the message.
* Use `-5` to reveal the original message.


3. **Click "Run Cipher Operation":** The result will appear in the bottom box.

## 📂 Project Structure

```text
.
├── CaesarCipherPro.java    # The source code
├── cipher_logo.png         # (Optional) Image for the header
└── README.md               # This documentation

```


📸 Tools


<img width="602" height="857" alt="image" src="https://github.com/user-attachments/assets/ee16e525-81a6-4c4a-81a8-3db39d9be466" />


## 👤 Author

Farhan Ismail

## 📄 License


This project is open source and free to use.


