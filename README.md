## Global Spectator Voice Chat for Fabric 1.20.1

Spectators can talk to each other across the map and between dimensions. Their voices play without directional effects. Install this add-on on the **server** with Fabric Loader 0.16.14 or later, [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) and [Simple Voice Chat](https://www.curseforge.com/minecraft/mc-mods/simple-voice-chat) 2.6.7 or newer for 1.20.1. Players need Simple Voice Chat to participate.

### Choose who hears spectator speech

- `/spectatorchat groupmode group_only` is the default. Spectators hear others in their own group. Ungrouped spectators hear other ungrouped spectators.
- `/spectatorchat groupmode spectator_only` lets all spectators hear one another, ignoring groups.
- `/spectatorchat groupmode group_plus_spectators` sends spectator speech to **all spectators and members of the speaker's group**, including group members still playing.

Use `/spectatorchat disable` to restore normal voice chat or `/spectatorchat enable` to turn the add-on back on. Commands require permission level 2 or the `global_spectator_vc.permission.command` permission.

### Credits

Unofficial backport by JustHari01 of [Global Spectator Voice Chat](https://modrinth.com/mod/voice-chat-global-spectator-chat) by DaXcess. [Original code](https://github.com/DaXcess/spectator-chat/tree/c564bbc6e42e19750c6a94336069e5a98cc487ff) and [backport source](https://github.com/JustHari01/Global-Spectator-Voice-Chat-1.20.1-Fabric-Backport) are MIT licensed. Includes [Fabric Permissions API](https://github.com/lucko/fabric-permissions-api) by Luck and contributors under MIT.

### Build and test

Run `gradle build` with JDK 21 and Gradle 8.14.3. Target Java 17. Run `java --class-path build/libs/global-spectator-vc-1.0.1+1.20.1-unofficial.1.jar tests/RoutingTest.java` to check recipient selection. This test does not use microphones or network connections.

AI tools assisted with porting, testing, icon design and documentation.
