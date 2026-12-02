# Scorching Star — Minecraft Forge 1.20.1

## Build on GitHub
1. Upload the contents of this folder to the root of a GitHub repository.
2. Open the **Actions** tab and select **Build Scorching Star**.
3. Wait for the run to finish with a green check.
4. Download the `ScorchingStar-Forge-1.20.1` artifact.
5. Extract the artifact ZIP and put the `.jar` in `.minecraft/mods`.

## Requirements
- Minecraft 1.20.1
- Forge 47.x
- Curios API for Forge 1.20.1

## Item
The item is registered as `scorchingstar:scorching_star`, has EPIC rarity, and is added to the Creative inventory under Ingredients and Tools & Utilities.
You can also use `/give @s scorchingstar:scorching_star`.

## Sound note
This project includes a newly synthesized, original fiery magical loop. It is not ripped from Bee Swarm Simulator. The client-side prototype plays it at moderate volume for about 10 seconds after the player drops to 15% health or lower while carrying the charm.

## Development note
This is a starter project for the requested visual/item/sound update. The sound trigger currently checks the player's inventory for the charm; full Curios-slot gameplay activation and the flame/Strength/Blaze Rod mechanics still need to be integrated and tested before treating this as a finished gameplay release.
