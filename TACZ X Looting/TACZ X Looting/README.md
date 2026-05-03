# TACZ Enchantment Compatibility Mod

This Minecraft Forge mod (1.20.1) enables various enchantments to work with **Timeless and Classics Zero (TACZ)** guns via anvil.

## Features
-   Allows applying weapon/tool enchantments to TACZ guns using enchanted books in an anvil.
-   Supported enchantments: Sharpness, Smite, Bane of Arthropods, Fire Aspect, Knockback, Sweeping Edge, Looting, Mending, Unbreaking, Efficiency.
-   Detects when a player kills a mob while holding a TACZ gun and applies Looting effects to drops.

## How it Works
-   Listens to `AnvilUpdateEvent` to allow combining TACZ guns with enchanted books containing supported enchantments.
-   Listens to `LootingLevelEvent` for Looting effects on kills.

## Requirements
-   Minecraft 1.20.1
-   Forge (tested with 47.2.0+)
-   Timeless and Classics Zero (TACZ) mod

## Building
1.  Clone or download this repository.
2.  Open a terminal in the project folder.
3.  Run `./gradlew build` (Linux/Mac) or `gradlew build` (Windows).
4.  The built jar file will be in `build/libs/`.

## Note on Enchanting
TACZ guns can now receive supported enchantments via anvil with enchanted books. Other effects (like damage bonuses from Sharpness) may require additional mods or TACZ support.
