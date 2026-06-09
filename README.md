# Newport Taxi Tester 🚕

An Android quiz application designed to help candidates prepare for Newport City Council's taxi and private hire vehicle (PHV) licensing knowledge test.

---

## 📖 About

Newport Taxi Tester is a study and practice tool for anyone applying for a taxi or private hire driver licence in Newport, Wales. The app presents multiple-choice questions covering the knowledge areas assessed in the official licensing examination, allowing candidates to test themselves and identify areas for improvement before sitting the real test.

---

## ✨ Features

- 📝 Multiple-choice quiz format
- 🗺️ Questions covering Newport-specific local knowledge and licensing regulations
- ✅ Instant feedback on correct and incorrect answers
- 📊 Score tracking per session
- 📱 Clean, easy-to-use Android interface

---

## 🛠️ Tech Stack

| Technology | Details |
|---|---|
| Language | Java |
| Platform | Android |
| Build System | Gradle |
| IDE | Android Studio |

---

## 🚀 Getting Started

### Prerequisites

- Android Studio (latest stable recommended)
- Android SDK (API level as specified in `app/build.gradle`)
- Java Development Kit (JDK 8+)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Masarat-G-Iqbal/Newport-Taxi-Tester.git
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select **File → Open**
   - Navigate to the cloned folder and open it

3. **Build the project**
   - Wait for Gradle to sync automatically
   - If it doesn't, click **File → Sync Project with Gradle Files**

4. **Run the app**
   - Connect an Android device via USB (with Developer Options & USB Debugging enabled), or launch an Android Virtual Device (AVD) from the AVD Manager
   - Click the **Run ▶** button or press `Shift + F10`

---

## 📂 Project Structure

```
Newport-Taxi-Tester/
├── app/                    # Main application module
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/       # Java source files (activities, logic)
│   │   │   ├── res/        # Layouts, drawables, strings, menus
│   │   │   └── AndroidManifest.xml
│   └── build.gradle        # App-level Gradle config
├── gradle/                 # Gradle wrapper files
├── build.gradle            # Project-level Gradle config
├── settings.gradle
└── gradlew / gradlew.bat   # Gradle wrapper scripts
```

---

## 🎯 Who Is This For?

This app is aimed at:
- Prospective taxi and private hire drivers applying for a Newport City Council licence
- Drivers renewing their licence who need to resit the knowledge test
- Anyone wanting to familiarise themselves with Newport local knowledge and licensing rules

---

## 🤝 Contributing

Contributions are welcome! If you'd like to add questions, fix bugs, or improve the UI:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add your feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## 📄 Licence

This project is open source. Please check the repository for licence details or contact the author for usage permissions.

---

## 👤 Author

**Masarat G Iqbal**
- GitHub: [@Masarat-G-Iqbal](https://github.com/Masarat-G-Iqbal)
