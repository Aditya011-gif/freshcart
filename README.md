# 🛒 FreshCart — Grocery Delivery App

A modern, premium Android grocery delivery application built with Kotlin, featuring a clean Material3 design, Room database persistence, and MVVM architecture.

> Inspired by apps like Blinkit & Zepto — groceries delivered in minutes ⚡

---

## 📱 Screenshots

| Login | Home | Cart | Checkout | Order Success |
|-------|------|------|----------|---------------|
| Gradient header with card form | Category chips + product grid | Bill summary + quantity controls | Address & payment | Gradient celebration screen |

---

## ✨ Features

- **🔐 OTP-based Login** — Simple phone + OTP authentication (demo OTP: `1234`)
- **🏪 Product Catalog** — 16 products across 5 categories (Fruits, Vegetables, Dairy, Bakery, Pantry)
- **🔍 Search & Filter** — Real-time search with category-based filtering via pill-shaped chips
- **🛒 Cart Management** — Add/remove items with quantity controls, persisted via Room DB
- **📋 Bill Summary** — Automatic total calculation with FREE delivery badge
- **📦 Checkout Flow** — Delivery address input + payment method selection (COD / Online)
- **🎉 Order Confirmation** — Immersive gradient success screen with order ID & delivery ETA
- **🌙 Dark Mode** — Full Material3 dark theme support
- **💾 Offline Persistence** — Cart data saved locally using Room database

---

## 🏗️ Architecture

```
MVVM (Model - View - ViewModel)
```

```
com.example.groceryapp/
├── data/
│   ├── local/
│   │   ├── AppDatabase.kt          # Room database singleton
│   │   ├── CartDao.kt              # Data Access Object for cart
│   │   └── CartItem.kt             # Room entity
│   ├── model/
│   │   └── Product.kt              # Product data class
│   └── repository/
│       ├── CartRepository.kt       # Cart business logic
│       └── ProductRepository.kt    # Product data source (mock)
├── ui/
│   ├── login/
│   │   └── LoginActivity.kt        # Authentication screen
│   ├── main/
│   │   ├── MainActivity.kt         # Home screen
│   │   ├── ProductAdapter.kt       # Product grid adapter
│   │   └── CategoryAdapter.kt      # Category chips adapter
│   ├── cart/
│   │   ├── CartActivity.kt         # Cart screen
│   │   └── CartAdapter.kt          # Cart items adapter
│   ├── checkout/
│   │   └── CheckoutActivity.kt     # Checkout screen
│   └── success/
│       └── OrderSuccessActivity.kt  # Order confirmation
└── viewmodel/
    └── MainViewModel.kt            # Shared ViewModel
```

---

## 🎨 Design System

| Element | Detail |
|---------|--------|
| **Theme** | Material3 (`Theme.Material3.Light/Dark.NoActionBar`) |
| **Primary Color** | Fresh Green `#2E7D32` |
| **Accent Color** | Amber Orange `#FF6F00` |
| **Typography** | System sans-serif-medium |
| **Corner Radius** | 8dp (small), 16dp (medium), 24dp (large), 50dp (pill) |
| **Icons** | Custom Material vector drawables + Emoji-based product display |
| **Dark Mode** | Full support with dedicated dark palette |

---

## 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| **Kotlin** | Primary language |
| **Android SDK 36** | Target & compile SDK |
| **Material3** | UI components & theming |
| **Room 2.8.4** | Local database (SQLite) |
| **LiveData** | Reactive UI updates |
| **ViewModel** | Lifecycle-aware state management |
| **ViewBinding** | Type-safe view access |
| **Coroutines** | Async database operations |
| **KSP** | Annotation processing (Room) |
| **Gradle 9.4.1** | Build system |

---

## 🚀 Getting Started

### Prerequisites

- Android Studio Ladybug or newer
- JDK 17
- Android SDK 36

### Build & Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/freshcart.git
   cd freshcart
   ```

2. **Open in Android Studio**
   - File → Open → Select the project directory

3. **Build the project**
   ```bash
   ./gradlew assembleDebug
   ```
   Or use Android Studio: `Build → Rebuild Project`

4. **Run on emulator/device**
   - Select a device and click ▶️ Run

### Login Credentials

| Field | Value |
|-------|-------|
| Phone | Any 10+ digit number |
| OTP | `1234` |

---

## 📂 Key Files

| File | Description |
|------|-------------|
| `libs.versions.toml` | Version catalog for all dependencies |
| `values/colors.xml` | Complete color palette (light + dark) |
| `values/themes.xml` | Material3 theme with custom styles |
| `values/dimens.xml` | Design tokens (spacing, sizing, typography) |
| `drawable/` | 14 custom drawables (gradients, shapes, vectors) |

---

## 📄 License

This project is for educational and demonstration purposes.

---

<p align="center">
  Built with 💚 using Kotlin & Material3
</p>
