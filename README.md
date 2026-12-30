# Result Checker - Mobile App Practice Project

Student: Muhammad Umair Liaqat
Roll No: 2023-uam-4662
7th Semester, BS Computer Science (Data Science)
Muhammad Nawaz Sharif University of Agriculture, Multan

## About
A practice mobile app for checking semester results with sample data.
Select a roll number (1 to 30) and a semester (1 to 8), then tap
CHECK RESULT to see subject marks, grades, percentage, GPA and
pass/fail status. The Toppers tab shows the top 10 students.

## Folder structure
- ResultChecker.apk ......... ready-to-install Android app (share this file)
- flutter_app/ .............. Dart / Flutter version of the same app
  - lib/main.dart ........... complete app code in Dart
  - pubspec.yaml ............ Flutter project settings
- android_native/ ........... native Android (Java) version used to build the APK
  - src/.../MainActivity.java  complete app code
  - res/ .................... app icon and resources
  - AndroidManifest.xml ..... app declaration

## Install
Copy ResultChecker.apk to any Android phone, tap it, and allow
"Install from unknown sources" if asked. Works fully offline.

## Run the Flutter version
1. Install Flutter SDK and Android Studio.
2. Open the flutter_app folder.
3. Run: flutter pub get
4. Run: flutter run        (on a connected phone or emulator)
5. Build APK: flutter build apk --release
