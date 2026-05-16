# Implementation Plan: Vidya-Vahini

This document outlines the steps to successfully run the **Vidya-Vahini – Student Commute Buddy** application in Android Studio.

## 1. Prerequisites
- **Android Studio** (Hedgehog or later recommended)
- **Firebase Account** (Google account)

## 2. Firebase Configuration (CRITICAL)
The app uses Firebase for Authentication and Realtime Database.

> [!IMPORTANT]
> I have created a **placeholder** `google-services.json` in your `app/` folder. This will allow the project to build and run so you can see the UI, but **Firebase features (Login, Pings) will not work** until you replace it with your own.

### To get Firebase working:
1.  Go to [Firebase Console](https://console.firebase.google.com/).
2.  Create a new project named **Vidya-Vahini**.
3.  Add an **Android App** to the project.
    - Package Name: `com.vidyavahini.app`
4.  Download the **real** `google-services.json` file.
5.  Overwrite the placeholder file in the `app/` directory (`Vidya Vahini/app/google-services.json`).
6.  In Firebase Console, enable:
    - **Authentication**: Email/Password method.
    - **Realtime Database**: Start in **test mode** (or set rules to allow read/write).

## 3. Project Structure
- **Activities**: UI logic for Splash, Login, Dashboard, etc.
- **Models**: Data structures for Users, Bus Pings, and Breakdowns.
- **Adapters**: Logic for lists (Routes and Timeline).
- **Layouts**: XML files for Material Design UI.

## 4. Key Features
- **Real-time Updates**: Uses Firebase listeners to update the Dashboard instantly when a bus is pinged.
- **ETA Simulation**: Automatically calculates time remaining based on the selected landmark.
- **Breakdown Alerts**: Shows a popup dialog to all students on the route when a breakdown is reported.
- **Safe Reach**: Opens the SMS app with a pre-filled message to notify parents.

## 5. Running the App
1.  Open Android Studio.
2.  Select **Open** and navigate to the `Vidya Vahini` folder.
3.  Wait for Gradle to sync (ensure you have an active internet connection).
4.  If you see a path error regarding "ドキュメント", the `gradle.properties` file already has the fix (`android.overridePathCheck=true`).
5.  Click **Run** (Green play button) and select an Emulator or a physical device.

## 6. Permissions
The app requests:
- `INTERNET`: For Firebase connectivity.
- `SEND_SMS`: For the Safe Reach feature.
