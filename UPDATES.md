# Updates

Neuester Eintrag oben.

## 2026-12-11 (2)

Mod-Version 3.2.0 → 3.3.0. Abhängigkeiten unverändert.

### Versionsprüfung über die Mod Protocol API

- Der eigene Handshake (Paket `feature/handshake`, Versions-Payloads, Konfigurations-Task) ist entfallen. Stattdessen steht in
  `fabric.mod.json` unter `custom` → `fabric:mod_protocol_v1` die Bedingung `"require_client": "${version}"`.
- Der Server lässt weiterhin nur Clients mit genau derselben Mod-Version ein. Clients ohne die Mod oder mit Vanilla-Minecraft
  lehnt er ab. Die Meldung ist übersetzt und listet alle abweichenden Mods auf einmal, nicht mehr nur die erste.
- Wie bisher verlangt nur der Server die Mod. Ein Client mit der Mod kann weiterhin andere Server betreten.
- Der Gametest gegen den dedizierten Server prüft jetzt, dass der Server die Protokollversion des Clients kennt.
- Die Mod Protocol API ist in der Fabric API noch als experimentell markiert. Sie ist aber Teil der Fabric API und wird mit ihr ausgeliefert.

### Kontexte für Tasten (Key Mapping API)

- G (Gürtel benutzen) wirkt nur im Spiel (`IN_GAME`).
- Die Steuerung zeigt Konflikte damit nur noch, wenn beide Tasten in derselben Situation wirken.

## 2026-12-11

Update auf Minecraft 26.4, Mod-Version 3.1.1 → 3.2.0.

| | Alt | Neu |
|---|---|---|
| Minecraft | 26.3 | 26.4 |
| Fabric API | 0.165.0+26.3 | 0.169.3+26.4 |
| Fabric Loom | 1.19.3 | 1.20.1 |
| Gradle (Wrapper) | 9.8.2 | 9.9.4 |
| Fabric Loader | 0.20.1 | 0.20.1 (weiterhin aktuell) |
| Java | 25 | 25 (unverändert, auch 26.4 verlangt Java 25) |

Loom 1.20 braucht mindestens Gradle 9.9.

### Auswirkungen

- Server und alle Mitspieler brauchen Minecraft 26.4 und diese Mod-Version. Der Handshake lehnt ältere Versionen beim Beitritt ab.
- Im Launcher gilt jetzt das Profil **fabric-loader-26.4**. `installieren.cmd` richtet es ein.
- Eine Welt, die einmal mit 26.4 geöffnet wurde, lässt sich mit 26.3 nicht mehr öffnen.

### Anpassungen am Code

- Slots in Menüs sind seit 26.4 eigene Widgets in Bildschirmkoordinaten: Gürtel-Panel vor `extractSlots` mit `leftPos`/`topPos`, `hoveredSlot` → `getHoveredSlot()`, `hasClickedOutside` hat nur noch die Mausposition, `extractBackground` und `extractContents` nur noch den Grafik-Parameter.
- `Slot` braucht eine `Slot.Section`: Gürtelplatz `EQUIPMENT` (wie die Zweithand), die 6 Plätze `CONTAINER`.
- `EntityRendererRegistry` der Fabric API ist entfallen, jetzt `EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ...)`.
- HUD-Elemente der Fabric API bekommen keinen `DeltaTracker` mehr.
- `Entity.hurt` ist veraltet, jetzt `hurtServer` (Pokéball reizt Tiere).
- `RenderPipelines.GUI_TEXTURED` → `GuiPipeline.TEXTURED`, `AttachmentRegistry.builder()` → `AttachmentRegistry.create(...)`.

### Offene Punkte und Empfehlungen

- **Mod Protocol API** (seit Fabric API 0.167): umgesetzt, siehe Eintrag „2026-12-11 (2)“.
- **Key-Mapping-Kontexte** (seit Fabric API 0.167): umgesetzt, siehe Eintrag „2026-12-11 (2)“.
- Minecraft 26.4.1 ist als Release Candidate angekündigt.
