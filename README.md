# 🔐 SecureFileCipher-Java

A simple yet effective Java-based file encryption and decryption tool using a Caesar Cipher algorithm. This project demonstrates file handling, string manipulation, and basic encryption techniques in Java.

---

## 📌 Features

- 🔒 Encrypt text files using a shift-based cipher
- 🔓 Decrypt encrypted files back to original content
- 📂 Supports any `.txt` file
- ⚡ Fast and lightweight implementation
- 🧠 Beginner-friendly logic with clean structure

---

## 🛠️ Technologies Used

- Java
- File I/O (BufferedReader, BufferedWriter)
- String Manipulation

---

## 📥 How It Works

1. User provides:
   - Input file path
   - Output file name
   - Encryption key (integer)
   - Operation (Encrypt / Decrypt)

2. Program reads the file line by line

3. Applies Caesar Cipher:
   - Encryption → shifts characters forward
   - Decryption → shifts characters backward

4. Saves processed content into a new file

---

## ▶️ How to Run

### Step 1: Compile
```bash
javac FileEncryptionDecryption.java
