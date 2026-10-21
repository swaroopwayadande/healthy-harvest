# Healthy Harvest

Healthy Harvest is an Android-based agricultural companion app built with Java and Android Studio. The project provides farmers with a simple dashboard for crop information, weather insights, crop disease details, government schemes, market information, and account access features such as login and signup.

The repository is named `healthy-harvest`, while the Android app package and display name are based on `AgriCrop`.

## Project Overview

This app aims to support farmers by bringing key agricultural information into one mobile application. It includes:

- user authentication using SQLite
- dashboard navigation for key agricultural features
- crop-specific information screens
- disease information pages for major crops
- weather summary screen with forecast cards
- schemes and market-related sections
- profile and contact-related screens

## Features

### 1. Authentication
- Sign up with name, email, and password
- Login with email and password validation
- Local SQLite database for storing user details

### 2. Dashboard / Home Page
- Navigation cards for:
  - Weather
  - Crop Information
  - Crop Diseases
  - Schemes
  - Contact
  - Market

### 3. Crop Information
The app includes crop-specific information screens for common crops, including:
- Rice
- Wheat
- Maize
- Sugarcane
- Groundnut
- Bajra
- Tomato
- Cotton

Each crop has dedicated detail and info pages.

### 4. Disease Information
Disease screens are available for the major crop categories, including:
- rice disease
- wheat disease
- maize disease
- sugarcane disease
- groundnut disease
- bajra disease
- tomato disease
- cotton disease

### 5. Weather Section
- weather summary screen
- current data placeholders for temperature, humidity, wind, and precipitation
- forecast list using RecyclerView

### 6. Additional Modules
- schemes information
- market activity
- contact page
- khata book / farm ledger area
- profile section
- news section

## Technology Stack

- Java
- Android SDK
- AndroidX libraries
- SQLite database
- Material Components
- RecyclerView
- ConstraintLayout
- Gradle build system

## Project Structure

```text
healthy-harvest/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/agricrop/
│   │   │   │   ├── MainActivity.java
│   │   │   │   ├── LoginActivity.java
│   │   │   │   ├── SignupActivity.java
│   │   │   │   ├── DatabaseHelper.java
│   │   │   │   ├── HomePage.java
│   │   │   │   ├── WeatherActivity.java
│   │   │   │   ├── DiseaseActivity.java
│   │   │   │   ├── MarketActivity.java
│   │   │   │   ├── SchemesActivity.java
│   │   │   │   ├── ContactActivity.java
│   │   │   │   └── ...
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── drawable/
│   │   │   │   └── values/
│   │   │   └── AndroidManifest.xml
│   │   └── androidTest/
│   ├── build.gradle
│   ├── proguard-rules.pro
│   └── .gitignore
├── .gitignore
├── build.gradle
├── gradlew
├── gradlew.bat
├── settings.gradle
└── README.md
```

## App Flow

1. User opens the app.
2. Main screen displays options to sign up or log in.
3. After login, the user reaches the home dashboard.
4. From the dashboard, they can navigate to weather, crops, disease control, schemes, contact, and market areas.
5. Crop and disease screens provide agricultural guidance and reference content.

## Setup and Run

### Prerequisites
- Android Studio
- JDK 17 or compatible version
- Android SDK with API level 34 configured
- Gradle wrapper support

### Steps
1. Clone the repository:

```bash
git clone https://github.com/swaroopwayadande/healthy-harvest.git
```

2. Open the project in Android Studio.
3. Let Gradle sync the project.
4. Connect an Android emulator or physical device.
5. Run the app from the `app` module.

## Build Information

The project uses Android application configuration with:
- `compileSdk 34`
- `minSdk 21`
- `targetSdk 34`
- Java 8 compatibility

## Notes

- This is a local Android application project focused on agricultural guidance.
- Some sections appear to use static/demo data rather than live APIs.
- Authentication is handled locally through SQLite rather than a remote backend.
- The project is best suited for learning, demo, and campus/project showcase purposes.

## Screens and Modules

The repository includes a rich set of screens and activities, including:
- `MainActivity`
- `LoginActivity`
- `SignupActivity`
- `HomePage`
- `WeatherActivity`
- `DiseaseActivity`
- `MarketActivity`
- `SchemesActivity`
- `ContactActivity`
- `ProfileActivity`
- `KhataBook`
- `MyCropActivity`
- multiple crop detail and disease detail activities

## License

This project does not currently include a license file in the repository, so no explicit license has been declared.

## Author

- swaroopwayadande

## Repository

https://github.com/swaroopwayadande/healthy-harvest

## Summary

Healthy Harvest is an Android agricultural utility app designed to help farmers access crop information, disease guidance, weather overview, and scheme-related details from a single mobile interface. It is structured as a Java-based Android project with a local SQLite authentication layer and a multi-screen navigation experience.
