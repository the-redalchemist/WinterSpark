# WinterSpark Plugin

WinterSpark ist ein Minecraft-Plugin, das Serverbetreibern ermöglicht, spezielle "Sparkle"-Blöcke zu verwalten und zu konfigurieren. Diese Blöcke können hinzugefügt, entfernt und so konfiguriert werden, dass sie bestimmte Materialien verbrauchen oder mit bestimmten Kosten verbunden sind.

## Funktionen

- Füge bestimmten Blöcken Sparkle-Effekte hinzu.
- Füge Blöcke zur Sparkle-Liste hinzu oder entferne sie.
- Konfiguriere das Material, das von Sparklenden Blöcken verbraucht wird.
- Setze die Kosten, die mit Sparklenden Blöcken verbunden sind.

## Befehle

### `/spark`

Der Hauptbefehl zur Verwaltung von Sparkle-Blöcken. Dieser Befehl hat mehrere Unterbefehle:

- **`/spark add <block>`**: Fügt einen Block zur Liste der Sparkle-Blöcke hinzu.
- **`/spark remove <block>`**: Entfernt einen Block von der Liste der Sparkle-Blöcke.
- **`/spark type <block>`**: Setzt das Material, das beim Sparkeln eines Blocks verbraucht wird.
- **`/spark cost <amount>`**: Legt die Kosten fest, die mit dem Sparkeln eines Blocks verbunden sind.

## Konfiguration (`config.yml`)

Die `config.yml`-Datei ermöglicht es dir, verschiedene Aspekte des WinterSpark-Plugins zu konfigurieren.

### `/sparkleCost`

Die Menge an Gegenständen, die beim Sparkeln eines Blocks verbraucht wird.

### `/sparkleBlockConsume`

Das Material, das beim Sparkeln eines Blocks verbraucht wird.

### `sparkleBlocks`

Eine Liste von Blöcken, die als Sparkle-Blöcke gelten. Beispiel:

```yaml
sparkleBlocks:
  - white_wool
  - orange_wool
```