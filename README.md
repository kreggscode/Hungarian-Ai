# 🇭🇺 Hungarian AI - Learn Hungarian with AI

A premium, visually stunning Android application for learning the Hungarian language, powered by AI and featuring glassmorphic design.

## ✨ Features

### 🔤 Hungarian Alphabet
- Complete 44-letter Hungarian alphabet
- Pronunciation guides for each letter
- Example words with translations
- Text-to-Speech pronunciation

### 📚 Vocabulary
- 60+ essential Hungarian words
- Organized by categories (Greetings, Food, Numbers, Colors, Days, Emotions)
- Pronunciation guides
- Audio playback for all words
- Filter by category

### 📷 Smart Scanner
- ML Kit powered object detection
- Instant Hungarian translation
- Camera-based learning
- On-device processing (no data sent to servers)

### 💬 AI Chat Assistant
- Powered by Pollinations AI (temperature=1.0)
- Expert Hungarian language teacher
- Conversation history context
- Fallback responses for offline mode
- No API key required

### 🎨 Premium UI/UX
- Glassmorphic design with blur effects
- Animated gradient buttons with spring physics
- Floating navigation bar (hidden on chat screen)
- Dark/Light mode toggle
- Edge-to-edge design
- Hungarian flag-inspired color scheme (Red, Orange, Amber)

## 🏗️ Architecture

### Tech Stack
- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Architecture:** MVVM + Clean Architecture
- **Dependency Injection:** Hilt/Dagger with KSP
- **Networking:** Ktor HTTP Client
- **AI:** Pollinations AI API
- **ML:** Google ML Kit
- **Camera:** CameraX
- **TTS:** Android Text-to-Speech
- **Storage:** DataStore Preferences

### Project Structure
```
app/
├── data/
│   ├── api/           # Pollinations AI service
│   ├── model/         # Data models
│   └── repository/    # Data repositories
├── di/                # Dependency injection modules
├── ui/
│   ├── components/    # Reusable UI components
│   ├── screens/       # App screens
│   └── theme/         # Colors, typography, theme
├── utils/             # Utility classes (TTS, etc.)
└── viewmodel/         # ViewModels for each screen
```

## 🎨 Premium UI Components

### GlassmorphicCard
Frosted glass effect with blur and semi-transparent backgrounds

### AnimatedGradientButton
Spring-animated buttons with gradient backgrounds

### FloatingNavigationBar
Truly floating navigation with glassmorphic effect

### PulsingIcon
Breathing animations for AI features

### StatCard
Metric display cards with icon badges

## 📱 Screens

1. **Home** - Stats, quick actions, learning categories
2. **Alphabets** - Grid of all 44 Hungarian letters
3. **Vocabulary** - Categorized word list with filters
4. **Scanner** - Camera-based object translation
5. **Chat** - AI assistant (no floating nav bar)

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17+
- Android SDK 26+

### Installation
1. Clone the repository
```bash
git clone https://github.com/kreggscode/Hungarian-Ai.git
```

2. Open in Android Studio

3. Sync Gradle files

4. Run on emulator or device

### Build
```bash
./gradlew assembleDebug
```

## 🔑 Key Features Implementation

### Pollinations AI Integration
```kotlin
// CRITICAL: Temperature must be 1.0
val request = ChatRequest(
    model = "openai",
    messages = messages,
    temperature = 1.0, // Required for Pollinations AI
    max_tokens = 1000
)
```

### Text-to-Speech
```kotlin
val ttsHelper = TextToSpeechHelper(context)
ttsHelper.speak("Szia!") // Speaks Hungarian text
```

### ML Kit Scanner
```kotlin
// On-device object detection
// No data leaves the device
```

### Dark Mode
```kotlin
// Persisted with DataStore
val isDarkMode by dataStore.data
    .map { it[darkModeKey] ?: false }
    .collectAsState(initial = false)
```

## 📄 Documentation

- [Landing Page](docs/index.html)
- [Privacy Policy](docs/privacy.html)
- [Terms & Conditions](docs/terms.html)
- [Icon Generator](docs/icon-generator.html)

## 🎨 Color Scheme

- **Primary:** #D32F2F (Hungarian Red)
- **Secondary:** #388E3C (Forest Green)
- **Tertiary:** #F57C00 (Warm Orange)
- **Accent:** #FFB74D (Golden Amber)

## 📦 Dependencies

```kotlin
// Core
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.compose.material3:material3")

// Hilt (using KSP, not KAPT)
implementation("com.google.dagger:hilt-android:2.48")
ksp("com.google.dagger:hilt-android-compiler:2.48")

// Ktor for Pollinations AI
implementation("io.ktor:ktor-client-android:2.3.6")

// ML Kit
implementation("com.google.mlkit:object-detection:17.0.1")

// CameraX
implementation("androidx.camera:camera-camera2:1.3.1")
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📧 Contact

**Developer:** KreggsCode  
**Email:** kreg9da@gmail.com

## 📝 License

This project is created for educational purposes.

## 🙏 Acknowledgments

- Pollinations AI for free AI API
- Google ML Kit for on-device ML
- Hungarian language resources
- Material Design 3 guidelines

---

Made with ❤️ by KreggsCode
