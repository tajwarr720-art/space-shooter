# Space Shooter

A 2D arcade space shooter built in Java using Greenfoot. Fight through score-based enemy waves, battle bosses, collect coins, and upgrade your weapons and spaceship. Created as a final project for Fundamentals of Programming II at Montclair State University.

![Gameplay](screenshots/gameplay.png)

## Features

- 8 enemy types, including 2 bosses, with score-based waves
- Upgrade shop with five different weapons
- Spaceship upgrades: engine, fire rate, damage, armor, and shields
- Saved coins, upgrades, and high scores between sessions
- Background music and sound effects

## Controls

- Move: WASD or arrow keys
- Shoot: Spacebar

## Programming Concepts

- **Inheritance:** Enemy and boss classes extend a shared Enemy class.
- **Polymorphism:** Overridden methods give each enemy its own behavior.
- **Event handling:** Responding to player input and game events.
- **Exception handling:** A custom exception handles insufficient coins when buying upgrades.
- **File I/O:** Coins, upgrades, and high scores are saved to files.

## Technologies Used

- Java
- Greenfoot

## How to Run

1. Install Greenfoot (free) from greenfoot.org.
2. Download or clone this repository.
3. Open `project.greenfoot` in Greenfoot.
4. Click Run to start the game.
