# 🎮 Rollerball — Accelerometer-Based Mini Game

Rollerball is a simple Android game that uses the **device accelerometer** to control a moving ball.  
Your goal: **roll the ball past 4 moving walls without touching any of them**.  
A shake gesture starts a new game, and tapping the screen simulates shaking when using an emulator.

---

## ✨ Features

- ⚽ **Tilt-controlled ball movement** using the accelerometer  
- 🧱 **Four moving walls** acting as obstacles  
- 📱 **Shake device to start a new game** (tap to shake on emulator)  
- 💥 **Collision detection** between ball and walls  
- 🏆 **Win message** when the player reaches the bottom  
- 🎨 Smooth drawing using a custom `SurfaceView` and game loop thread

---

## 🧩 Architecture Overview

The game uses a small, focused structure:

- **MainActivity**  
  Handles sensor input and passes acceleration data to the game.
  
- **RollerSurfaceView**  
  Custom `SurfaceView` that hosts the game and manages drawing.

- **RollerThread**  
  The game loop: updating logic + drawing frames.

- **RollerGame**  
  Core logic: ball movement, wall movement, collision detection.

- **Ball**  
  Drawn as a circle, moves based on sensor data.

- **Wall**  
  Rectangular moving obstacles that bounce left/right.

---

## 📱 Screenshots

### 1. Game Example — First Run  
<img src="./screenshots/1.png" width="300"/>

### 2. Game Example — Another Run  
<img src="./screenshots/2.png" width="300"/>

---

## 🛠 Technologies Used

- Android (Kotlin)
- Custom `SurfaceView` rendering
- Multithreading with `Thread`
- Accelerometer sensor (`SensorManager`)
- Canvas drawing API

---

## ▶ How to Play

1. Open the app — the ball appears at the top.
2. Tilt the phone to steer the ball.  
3. Avoid the four moving walls.  
4. Reach the bottom to **win** 🎉  
5. Shake the phone to start a new game (or tap the screen on emulator).

---

## 📦 Project Files

- `Ball.kt` — Ball physics + drawing  
- `Wall.kt` — Moving obstacles  
- `RollerGame.kt` — Game logic  
- `RollerThread.kt` — Game loop thread  
- `RollerSurfaceView.kt` — Drawing surface  
- `MainActivity.kt` — Accelerometer + UI entry point  

---
