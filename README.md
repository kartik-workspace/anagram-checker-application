# 🔠 Anagram Checker

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue.svg)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Android-API%2021+-green.svg)](https://developer.android.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Build](https://github.com/YourUserName/AnagramChecker/actions/workflows/android-ci.yml/badge.svg)](https://github.com/YourUserName/AnagramChecker/actions)

---

### 📱 Project Description
**Anagram Checker** is a simple Android application built with **Kotlin** that checks if two words or phrases are anagrams of each other.  
It ignores spaces, punctuation, and case sensitivity, providing a clean and fast user experience.  
This project demonstrates best practices like ViewBinding, modular utility classes, and unit testing — perfect for learning or showcasing Android development skills.

---

## ✨ Features

✅ Check if two words or sentences are anagrams  
✅ Ignores spaces, punctuation, and capitalization  
✅ Handles Unicode characters (e.g., résumé vs sérumé)  
✅ Clean and modern UI with ViewBinding  
✅ Includes unit tests for validation logic  
✅ Lightweight and fast performance  

---

## 🧠 How It Works
1. Takes two strings as input.  
2. Normalizes them — removes non-letter characters and converts to lowercase.  
3. Compares the frequency of each character in both strings.  
4. Displays whether they are anagrams.

---

## 📸 Screenshots

| Input Screen | Result Screen |
|---------------|---------------|
| ![Input Screen](screenshots/screen1.png) | ![Result Screen](screenshots/screen2.png) |

> _Tip:_ Place your screenshots inside a `/screenshots` folder at the root of the project.

---

## ⚙️ Installation & Setup

### Prerequisites
- [Android Studio](https://developer.android.com/studio) (latest version)
- Kotlin plugin enabled
- Minimum SDK: 21 (Android 5.0)
- JDK 17 or higher

### Steps

1. **Clone this repository**
   ```bash
   git clone https://github.com/YourUserName/AnagramChecker.git
   cd AnagramChecker
Open in Android Studio

File → Open → select the project folder

Wait for Gradle to sync

Build & Run

Click ▶️ “Run” on emulator or connected device

Enter two phrases and tap Check Anagram

Run Unit Tests

./gradlew test

🧩 Example Pairs
Word / Phrase 1	Word / Phrase 2	Result
listen	silent	✅ Anagram
A gentleman	Elegant man	✅ Anagram
The eyes	They see	✅ Anagram
Hello	World	❌ Not an anagram
🧪 Tech Stack

Language: Kotlin

Architecture: Single Activity + Utility Class

UI: XML Layout + ViewBinding

Testing: JUnit

Build Tool: Gradle

🧰 Project Structure
AnagramChecker/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/yourpackagename/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   └── utils/AnagramUtils.kt
│   │   │   └── res/layout/activity_main.xml
│   │   ├── test/java/com/yourpackagename/AnagramUtilsTest.kt
│   └── build.gradle
│
├── screenshots/
│   ├── screen1.png
│   └── screen2.png
│
├── .github/workflows/android-ci.yml
├── .gitignore
├── LICENSE
└── README.md

💡 Future Improvements

Add dark mode 🌙

Support live check (auto update result as user types)

Add Material3 UI components

Localization (multi-language support)

🤝 Contributing

Contributions are welcome!
If you'd like to add features or fix bugs:

Fork the repository

Create a new branch

Commit your changes

Submit a Pull Request

Please ensure your code passes all tests before submission.

🪪 License

This project is licensed under the MIT License — see the LICENSE
 file for details.

🧑‍💻 Author

👋 Kartik Waghmare
📱 Android Developer | Kotlin Enthusiast
🌐 GitHub
 • Instagram

⭐ If you found this project helpful, don’t forget to give it a star on GitHub!


---

### ✅ To finalize before pushing:
- Replace `YourUserName` with your **GitHub username** (e.g., `articulatekartik`).
- Add 2 screenshots in `screenshots/screen1.png` and `screenshots/screen2.png`.
- (Optional) Create a small `LICENSE` file:
  ```text
  MIT License

  Copyright (c) 2025 Kartik Waghmare

  Permission is hereby granted, free of charge, to any person obtaining a copy...


Commit:
```bash
git add README.md LICENSE screenshots/
git commit -m "Add complete README and license"
git push
