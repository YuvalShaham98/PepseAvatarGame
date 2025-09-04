# Pepse Game
![Hero Screenshot](assets/HeroScreenshot.png)

## Project Description
Pepse Game is a 2D platformer with a dynamic and living environment. The player controls an Avatar that can run, jump, and interact with a procedurally generated world. The game features a day–night cycle, animated flora, collectible fruits, and an energy system that balances movement and rest.

## Features
- Avatar: idle, running, and jumping animations with responsive controls  
- Dynamic world: sky, sun, day–night transitions  
- Energy system: depletes during movement and regenerates while resting  
- Flora: trees, trunks, leaves, and fruits that grow, fall, and can be collected  
- Procedural terrain: generated with noise for natural variation  
- Centralized game management: object lifecycle, collisions, and world updates  

## Gallery
Hero Gameplay | Day–Night Cycle | Forest Scene  
---|---|---  
![Gameplay](assets/Gameplay.png) | ![Day Night](assets/DayNight.png) | ![Forest](assets/Forest.png)  

## How It Works
- PepseGameManager manages the world, updates, and object lifecycle  
- Terrain generates natural-looking ground using NoiseGenerator  
- Sun, SunHalo, Night simulate lighting and transitions  
- Avatar is controlled by the player and uses energy  
- Tree, Trunk, Leaf, Fruit, Flora provide interactive and renewable elements  
- Energy system manages resource consumption and regeneration  

## Technologies
Java, DanoGameLab, IntelliJ IDEA

## Extensions (ideas)
Multiplayer, enemies, weather effects, seasonal changes, quests, advanced UI

## Credits
Developed by Yuval Jacobs and collaborators. Thanks to DanoGameLab for the framework.
