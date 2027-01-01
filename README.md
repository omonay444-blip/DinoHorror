# DinoHorror 0.1.0 — Forge 1.16.5

A minimal playable prototype containing a hostile velociraptor entity.

## Build
GitHub Actions builds the mod on every push. Download the `DinoHorror-1.16.5-Forge` artifact from the Actions run.

## Test in Minecraft
Install Minecraft 1.16.5 with Forge 36.2.42, copy the built jar into `.minecraft/mods`, launch the game, then run:
```
/summon dinohorror:velociraptor
```
The current prototype uses the vanilla zombie renderer as a temporary visual placeholder. Custom dinosaur model, textures, sounds and advanced horror AI are not yet implemented.


Build validation is performed with GitHub Actions for Forge 1.16.5.
