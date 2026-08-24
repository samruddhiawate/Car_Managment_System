# Car Parking Management System

## Overview

The Car Parking Management System is an Android application developed to simplify the process of finding and booking parking spaces. The application allows users to browse available parking locations, view parking details, select parking slots, and confirm bookings through a simple and user-friendly interface.

The system uses **Firebase Firestore** as a cloud database to provide real-time data synchronization. This allows multiple users on different mobile devices to access the same parking information and see booking updates across devices.

The project is developed using **Android Studio and Java** and demonstrates Android application development, Firebase integration, real-time database operations, activity navigation, and parking slot management.

## Objectives

* Develop a simple and user-friendly mobile parking management application.
* Allow users to browse different parking locations.
* Display parking details before booking.
* Provide parking slots based on different floors.
* Allow users to select and book available parking slots.
* Prevent duplicate booking of the same parking slot.
* Store booking information in a centralized cloud database.
* Synchronize parking booking information across multiple devices in real time.
* Provide a convenient way to view booking information.

## Features

### User Features

* User-friendly Android interface.
* Parking location selection.
* Parking location listing.
* Parking detail view.
* Multi-floor parking slot selection.
* Slot selection and unselection.
* Parking slot booking.
* Booking confirmation.
* View booking information.
* Real-time booking synchronization.
* Multi-device access.

### Real-Time Features

The application uses Firebase Firestore to maintain centralized booking information.

For example:

```text
User A Mobile
      |
      | Books A03
      v
Firebase Firestore
      |
      +----------------+
      |                |
      v                v
User A Mobile      User B Mobile
                  A03 appears
                  as booked
```

When one user books a parking slot, the booking information is stored in Firestore. Other users connected to the application can receive the updated booking information without relying on the local SQLite database.

## Technology Stack

### Frontend / Android

* Java
* Android Studio
* XML
* Android SDK
* AndroidX
* Material Design Components

### Backend / Cloud Database

* Firebase Firestore
* Firebase Authentication

### Development Tools

* Android Studio
* Gradle
* Git
* GitHub

## Application Flow

```text
MainActivity
     |
     v
HomeActivity
     |
     | Select Location
     v
ParkingListActivity
     |
     | Select Parking
     v
ParkingDetailActivity
     |
     | Book
     v
SlotBookingActivity
     |
     | Select Slot
     | Confirm Booking
     v
Firebase Firestore
     |
     v
BookingActivity
     |
     v
View Booking Information
```

## Project Structure

```text
Car_Managment_System/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com.example.carparking/
│           │       │
│           │       ├── MainActivity.java
│           │       ├── HomeActivity.java
│           │       ├── ParkingListActivity.java
│           │       ├── ParkingDetailActivity.java
│           │       ├── SlotBookingActivity.java
│           │       ├── BookingActivity.java
│           │       └── FirebaseHelper.java
│           │
│           └── res/
│               ├── layout/
│               ├── drawable/
│               ├── mipmap/
│               └── values/
│
├── google-services.json
├── build.gradle
└── settings.gradle
```

## Main Components

### MainActivity

The starting screen of the application.

It provides a button that allows the user to start the parking booking process and navigate to `HomeActivity`.

### HomeActivity

The home screen allows users to select a parking location.

Available locations can include:

* Nagala Park
* D-Mart Kolhapur
* Railway Station Parking
* Bus Stand Parking

The selected location is then used to display relevant parking information.

### ParkingListActivity

This activity displays available parking locations as parking cards.

Users can select a parking location to view its details.

### ParkingDetailActivity

This activity displays information about the selected parking location.

The user can click the Book button to proceed to the slot booking screen.

The selected parking information is passed to `SlotBookingActivity` using an Android Intent.

### SlotBookingActivity

This is the main booking screen.

Users can:

* Select Floor 1 or Floor 2.
* View available parking slots.
* Select a slot.
* Unselect a selected slot.
* Confirm the booking.

The booking information is then stored in Firebase Firestore.

### BookingActivity

This activity displays booking information stored in Firebase Firestore.

The application uses Firestore's real-time listener to receive changes to booking data.

### FirebaseHelper

`FirebaseHelper` provides methods for interacting with Firebase Firestore.

It is responsible for operations such as adding booking information to the cloud database.

## Firebase Firestore Database Structure

The application uses a `bookings` collection.

Example:

```text
bookings
│
├── document_id_1
│   ├── slot: "A03"
│   ├── floor: 1
│   ├── location: "D-Mart Parking"
│   └── status: "BOOKED"
│
├── document_id_2
│   ├── slot: "C02"
│   ├── floor: 2
│   ├── location: "Railway Station Parking"
│   └── status: "BOOKED"
```

Each booking is stored as a separate Firestore document.

## Real-Time Booking

One of the main features of the application is real-time booking synchronization.

Suppose User A books:

```text
Location: D-Mart Parking
Floor: 1
Slot: A03
Status: BOOKED
```

The information is stored in Firebase Firestore.

If User B opens the same parking location from another mobile device, the application can retrieve the latest booking information from Firestore.

This makes the system suitable for a multi-user parking environment.

## Why Firebase Firestore?

The initial version of the application used SQLite through `DBHelper.java`.

SQLite stores data locally on the individual device. Therefore, if User A booked a slot, User B using another mobile device would not automatically know about that booking.

Firebase Firestore solves this problem by providing a centralized cloud database.

| Feature                        | SQLite        | Firebase Firestore    |
| ------------------------------ | ------------- | --------------------- |
| Local storage                  | Yes           | No                    |
| Cloud database                 | No            | Yes                   |
| Multiple devices               | No            | Yes                   |
| Real-time synchronization      | No            | Yes                   |
| Centralized data               | No            | Yes                   |
| Offline support                | Limited/local | Supported by Firebase |
| Suitable for multi-user system | Limited       | Yes                   |

## Android Intents

The application uses explicit intents to navigate between activities.

For example:

```java
Intent i = new Intent(ParkingDetailActivity.this, SlotBookingActivity.class);
i.putExtra("name", name);
i.putExtra("location", location);
startActivity(i);
```

Here:

* `Intent` specifies the destination activity.
* `putExtra()` sends information to the next activity.
* `startActivity()` opens the destination activity.

The next activity can retrieve the information using:

```java
String name = getIntent().getStringExtra("name");
String location = getIntent().getStringExtra("location");
```

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/samruddhiawate/Car_Managment_System.git
```

### 2. Open the Project

Open the downloaded project using Android Studio.

### 3. Connect Firebase

Create a Firebase project and add the Android application to Firebase.

Use the same package name as the Android application:

```text
com.example.carparking
```

Download:

```text
google-services.json
```

Place it inside:

```text
app/
```

### 4. Enable Firestore

In the Firebase Console:

1. Open the project.
2. Go to Firestore Database.
3. Create a Firestore database.
4. Create the required `bookings` collection.
5. Configure Firestore security rules appropriately.

### 5. Sync Gradle

Open the project in Android Studio and allow Gradle to synchronize the project dependencies.

### 6. Run the Application

Connect an Android device or start an Android Emulator.

Then click:

```text
Run → Run 'app'
```

## Firebase Security

For development, Firestore rules may be configured for testing.

For a production application, Firebase Authentication and proper Firestore Security Rules should be implemented so that unauthorized users cannot create, modify, or delete booking information.

## Screenshots

Screenshots can be added to the repository using a dedicated folder:

```text
screenshots/
```

Recommended screenshots:

```text
screenshots/
├── home.png
├── parking-list.png
├── parking-details.png
├── slot-booking.png
├── booking-confirmation.png
└── booking-history.png
```

## Future Enhancements

The project can be further improved by adding:

* Firebase Authentication and user profiles.
* Admin dashboard for parking management.
* Real-time slot availability indicators.
* Automatic prevention of simultaneous bookings.
* Booking cancellation.
* Booking history for individual users.
* QR code-based parking entry and exit.
* Payment gateway integration.
* Google Maps integration.
* Parking search based on distance.
* Push notifications.
* Parking capacity management.
* Automatic booking expiry.
* Vehicle number registration.
* User-wise booking management.

## Advantages

* Simple and user-friendly interface.
* Cloud-based booking system.
* Real-time data synchronization.
* Supports multiple users and devices.
* Reduces manual parking management.
* Provides centralized booking information.
* Can be extended into a complete smart parking system.

## Limitations

* Requires an internet connection for cloud synchronization.
* Firebase configuration is required before running the application.
* The current version is primarily designed for demonstration and academic purposes.
* Advanced authentication, payment, and administrative features can be added in future versions.

## Future Scope

The Car Parking Management System can be developed into a complete smart parking platform by integrating IoT sensors, automated number plate recognition, online payments, navigation, parking availability prediction, and an administrative management system.

Integration with physical parking sensors could allow the application to automatically detect whether a parking slot is occupied or available.

## Conclusion

The Car Parking Management System demonstrates how an Android application can be integrated with Firebase Firestore to create a cloud-based and real-time parking management solution.

Unlike a local SQLite-based application, the Firebase-based implementation allows booking information to be shared across multiple devices. This provides a foundation for developing a scalable multi-user parking management system.

## Author

**Samruddhi Awate**

GitHub:
https://github.com/samruddhiawate/Car_Managment_System
