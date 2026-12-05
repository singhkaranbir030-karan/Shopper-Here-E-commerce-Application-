# 🛒 Shopper Here – E-Commerce Android Application

Shopper Here is an Android-based e-commerce application developed using Kotlin and Jetpack Compose. It provides users with an easy shopping experience through product browsing, search, wishlist, cart management, and checkout functionality.

The application follows the MVVM architecture and uses modern Android development tools and libraries.

## 📱 Features

- **User Authentication:** Login functionality using REST APIs.
- **Product Listing:** Display products fetched from an API.
- **Product Search:** Search for available products.
- **Product Categories:** Browse products by category.
- **Product Details:** View individual product information.
- **Wishlist:** Add products to your wishlist.
- **Shopping Cart:** Add, remove, and manage product quantities.
- **Cart Calculation:** Automatically calculate the total cart amount.
- **Checkout:** Checkout functionality for the shopping process.
- **Modern UI:** Responsive user interface built with Jetpack Compose and Material 3.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Programming Language |
| Jetpack Compose | Modern UI Development |
| Material 3 | UI Components and Design |
| MVVM | Application Architecture |
| Retrofit | REST API Integration |
| Hilt | Dependency Injection |
| StateFlow | Reactive State Management |
| Coroutines | Asynchronous Programming |
| Navigation Compose | Screen Navigation |
| Gson | JSON Serialization and Deserialization |

## 🏗️ Architecture

The application follows the **MVVM (Model-View-ViewModel)** architecture.

Main components:

- **UI Layer:** Jetpack Compose screens and reusable UI components.
- **ViewModel:** Manages UI-related data and application state.
- **Repository:** Handles data operations and API communication.
- **API Service:** Manages REST API requests using Retrofit.
- **Dependency Injection:** Hilt manages dependencies across the application.

### Application Data Flow

```text
Jetpack Compose UI
        |
        v
    ViewModel
        |
        v
    Repository
        |
        v
    Retrofit API
        |
        v
    REST API Response
        |
        v
    StateFlow
        |
        v
    Jetpack Compose UI
```

## 📂 Project Structure

```text
com.example.shoppers_here
│
├── data
│   ├── model
│   ├── repository
│   └── remote
│
├── di
│
├── navigation
│
├── ui
│   ├── screens
│   ├── components
│   └── theme
│
├── viewmodel
│
└── MainActivity.kt
```

*Note: This is a conceptual overview of the project structure.*

## 🚀 Getting Started

Follow these steps to run the application locally.

1. Clone the repository:

```bash
git clone https://github.com/singhkaranbir030-karan/Shopper-Here-E-Commerce-Application-.git
```

2. Open the project in Android Studio.

3. Allow Gradle to sync all dependencies.

4. Configure the API base URL in the appropriate dependency injection/network configuration file.

5. Connect an Android device or start an emulator.

6. Build and run the application.

## 📸 Screenshots

Add your application screenshots here to demonstrate the user interface.

Recommended screenshots:
- Login Screen
- <img width="1080" height="2400" alt="WhatsApp Image 2026-12-05 at 12 10 18 PM" src="https://github.com/user-attachments/assets/5ea3afb9-974f-4ff5-9449-15fb76553757" />

- Home Screen
- <img width="720" height="1600" alt="WhatsApp Image 2026-12-05 at 12 10 18 PM (1)" src="https://github.com/user-attachments/assets/8145db31-5704-409c-ac72-2649a052e4a5" />

- Product Listing
- <img width="720" height="1600" alt="WhatsApp Image 2026-12-05 at 12 10 18 PM (2)" src="https://github.com/user-attachments/assets/5f163f32-0e6e-4de3-ae36-53eea94d49a8" />

- Product Details
- <img width="720" height="1600" alt="WhatsApp Image 2026-12-05 at 12 30 53 PM" src="https://github.com/user-attachments/assets/90e31edf-4b6f-4aa4-83c4-baca5374e6a2" />

- Wishlist Screen
- <img width="1080" height="2400" alt="WhatsApp Image 2026-12-05 at 12 10 20 PM" src="https://github.com/user-attachments/assets/5a85578a-d1b7-487a-b5ca-2a457c7c6edb" />

- Shopping Cart
- <img width="1080" height="2400" alt="WhatsApp Image 2026-12-05 at 12 10 20 PM (1)" src="https://github.com/user-attachments/assets/20fa08db-96f4-4792-9f0f-46d45bd6158a" />

- Checkout Screen
- <img width="720" height="1600" alt="WhatsApp Image 2026-12-05 at 12 10 20 PM (2)" src="https://github.com/user-attachments/assets/0a4b2273-27aa-4c7d-b866-2b7661680fd4" />




## 📚 What I Learned

While developing Shopper Here, I gained practical experience in:

- Building Android applications using Kotlin.
- Developing modern UIs with Jetpack Compose.
- Implementing MVVM architecture.
- Integrating REST APIs using Retrofit.
- Managing UI states using StateFlow.
- Using Hilt for dependency injection.
- Implementing navigation between screens.
- Managing shopping cart operations and product quantities.
- Organizing application code using a layered architecture.

## 👨‍💻 Developer

**Karanbir Singh**

- GitHub: [singhkaranbir030-karan](https://github.com/singhkaranbir030-karan)
- LinkedIn: [Karanbir Singh](https://www.linkedin.com/in/karanbir-singh-316a33389/)

---

⭐ If you find this project interesting, feel free to explore the repository!
