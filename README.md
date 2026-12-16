# agape-minecraft

Plugin [Paper](https://papermc.io) pour Minecraft 26.4.

## Prérequis

- JDK 25 ou plus récent

## Commandes

| Commande | Effet |
| --- | --- |
| `./gradlew build` | Compile le plugin ; le jar est dans `build/libs/` |
| `./gradlew runServer` | Lance un serveur Paper de test (dans `run/`) avec le plugin chargé |

La première exécution de `runServer` s'arrête sur l'EULA : passer `eula=true` dans `run/eula.txt` puis relancer.

## Changer de version de Minecraft

Modifier `mcVersion` dans `gradle.properties`. Cette valeur sert à la dépendance `paper-api`,
à l'`api-version` du `plugin.yml` et au serveur de test.
