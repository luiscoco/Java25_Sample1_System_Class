
# Java 25 — System Class Samples ☕

This repository contains a collection of simple and practical **Java 25** examples that demonstrate how to use the **`java.lang.System`** class.  
The goal is to help developers understand and experiment with the most common `System` methods and fields used in real-world Java applications.

---

## 🧩 What You’ll Learn

These samples cover the following topics:

- **Standard Streams** — `System.out`, `System.err`, `System.in`, and how to redirect them  
- **Line Separator** — `System.lineSeparator()`  
- **Timing Utilities** — `currentTimeMillis()` vs. `nanoTime()`  
- **System Properties** — get, set, clear, and list all system properties  
- **Environment Variables** — read environment variables with `System.getenv()`  
- **Array Operations** — use `System.arraycopy(...)`  
- **Object Identity** — understand `System.identityHashCode(obj)`  
- **Process Control** — using `System.exit()` and `System.gc()`  
- **Logging (Java 9+)** — use `System.getLogger()`  
- **Library Helpers** — map library names with `System.mapLibraryName(...)`

All examples are written for **JDK 25** (LTS).

---

## 📁 Repository Structure

```
Java25_Sample1_System_Class/
 └─ src/
    └─ main/
       └─ java/
          ├─ demo/system/StdStreamsDemo.java
          ├─ demo/system/PropertiesDemo.java
          ├─ demo/system/EnvironmentDemo.java
          ├─ demo/system/TimingDemo.java
          ├─ demo/system/ArrayCopyDemo.java
          ├─ demo/system/ExitAndGcDemo.java
          ├─ demo/system/IdentityHashDemo.java
          └─ demo/system/LoggerDemo.java
```

Each file contains a focused, self-contained example that can be run independently.

---

## ⚙️ Prerequisites

- **Java Development Kit (JDK) 25** installed and available in your system path  
  Verify installation:
  ```bash
  java -version
  ```
  It should display something like:
  ```
  openjdk version "25.0.x"
  ```

---

## ▶️ How to Compile and Run

### Option 1 — Using `javac` and `java` (recommended for simplicity)

```bash
# Compile all .java files
javac -d target/classes $(find src/main/java -name "*.java")

# Run a specific demo (example)
java -cp target/classes demo.system.StdStreamsDemo
```

### Option 2 — Using IntelliJ IDEA or VS Code

1. Open the project in your IDE.  
2. Set the **Project SDK** to **JDK 25**.  
3. Open any demo file (e.g., `TimingDemo.java`).  
4. Click **Run ▶️** to execute the program.

### Option 3 — Using Maven

```bash
mvn -q clean compile
mvn -q exec:java -Dexec.mainClass=demo.system.StdStreamsDemo
```

---

## 🧠 Sample Descriptions

### 1. `StdStreamsDemo`
- Demonstrates `System.out`, `System.err`, and `System.in`.
- Shows how to redirect standard output and error streams.

### 2. `PropertiesDemo`
- Prints default system properties.
- Demonstrates how to set and clear properties dynamically.

### 3. `EnvironmentDemo`
- Reads environment variables with `System.getenv()`.
- Shows how to access specific environment entries.

### 4. `TimingDemo`
- Compares `System.currentTimeMillis()` and `System.nanoTime()`.
- Explains when to use each for accurate time measurement.

### 5. `ArrayCopyDemo`
- Uses `System.arraycopy(...)` to copy elements between arrays.
- Illustrates performance and safety benefits over manual loops.

### 6. `ExitAndGcDemo`
- Demonstrates `System.exit(status)` and `System.gc()`.
- Explains JVM termination codes and garbage collection triggers.

### 7. `IdentityHashDemo`
- Shows how `System.identityHashCode()` differs from overridden `hashCode()`.

### 8. `LoggerDemo`
- Uses `System.getLogger()` (available since Java 9).
- Demonstrates structured and leveled logging via the platform logger.

---

## 🧪 Tips and Notes

- `System.nanoTime()` is **monotonic** and ideal for measuring elapsed time.  
- `System.currentTimeMillis()` is wall-clock time and can be affected by system clock changes.  
- Environment variables (`System.getenv()`) are **read-only** within Java.  
- Avoid calling `System.exit()` in tests or IDEs; it terminates the JVM.  
- Always restore `System.out` and `System.err` if redirected temporarily.

---

## 📚 References

- Oracle Java 25 API — `java.lang.System`
- OpenJDK 25 Documentation
- Java Tutorials by Oracle

---

## 🪪 License

This project is open-source and intended for educational purposes.  
You may freely modify and use the code under the MIT License or similar.

---

## 🤝 Contributing

Contributions are welcome!  
If you’d like to add a new `System` class example:
1. Create a new file under `demo/system/`.
2. Keep the code minimal and well-commented.
3. Update this README to include your new example.

---

### ✨ Author
**Luis Coco**

Enjoy exploring Java’s `System` class — one of the most foundational parts of the JDK! 🚀
