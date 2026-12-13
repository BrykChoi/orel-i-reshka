# 🪙 Heads or Tails — Орёл и Решка

A beautiful and interactive coin-flipping web application inspired by the classic game of Heads or Tails.

## ✨ Overview

**Heads or Tails** is a simple yet elegant web application that simulates a coin toss.

The project combines Java-based random result generation with a visually engaging web interface. It features a smooth coin-flipping animation and a dreamy aurora-inspired background.

## 🎨 Features

- **Random Coin Flip:** Generates a random result using Java.
- **Animated Coin:** Smooth 3D-style coin rotation animation.
- **Aurora Background:** Beautiful animated aurora effects.
- **Twinkling Stars:** Subtle stars and floating particles.
- **Responsive Design:** Designed for a pleasant experience across different screen sizes.
- **English Interface:** Clean and simple English-language UI.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Random coin flip logic |
| TeaVM | Compiles Java code into JavaScript |
| HTML5 | Web page structure |
| CSS3 | Styling and animations |
| JavaScript | Web interactions |
| Maven | Project build and dependency management |

## 📁 Project Structure

```text
orel-i-reshka/
├── docs/
│   ├── index.html
│   ├── style.css
│   └── coinflip.js
├── src/
│   └── main/
│       ├── java/
│       │   └── com/orelireshka/
│       │       └── CoinFlip.java
│       └── resources/
│           ├── index.html
│           └── style.css
├── pom.xml
└── .gitignore
```

## 🚀 Run Locally

### 1. Clone the repository

```bash
git clone https://github.com/BrykChoi/orel-i-reshka.git
cd orel-i-reshka
```

### 2. Build the project

Make sure Java 21 and Maven are installed.

```bash
mvn clean package
```

### 3. Run the website locally

```bash
python3 -m http.server 8000 --directory docs
```

Open your browser and visit:

```text
http://localhost:8000
```

## 📌 Project Purpose

This project was created to explore Java programming, Java-to-JavaScript compilation with TeaVM, and front-end web development.

It demonstrates how Java logic can be integrated into a browser-based application with HTML, CSS, and JavaScript.

## 📄 License

This project is open-source and available under the MIT License.