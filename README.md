# WinterSpark Plugin

WinterSpark is a Minecraft plugin that allows server operators to manage and configure special "sparkle" blocks. These
blocks can be added, removed, and configured to consume specific materials or have a specific cost associated with them.

## Features

- Add sparkle effects to specific blocks.
- Add or remove blocks to/from the sparkle list.
- Configure the material consumed by sparkling blocks.
- Set the cost associated with sparkling blocks.

## Commands

### `/spark`

The main command for managing sparkle blocks. This command has several subcommands:

- **`/spark add <block>`**: Adds a block to the list of sparkle blocks.
- **`/spark remove <block>`**: Removes a block from the list of sparkle blocks.
- **`/spark type <block>`**: Sets the material consumed by sparkling a block
- **`/spark cost <amount>`**: Sets the cost associated with sparkling a block.

## Configuration (`config.yml`)

The `config.yml` file allows you to configure various aspects of the WinterSpark plugin.

### `/sparkleCost`

The amount of items consumed by sparkling a block.

### `/sparkleBlockConsume`

The material consumed by sparkling a block.

### `sparkleBlocks`

A list of blocks that are considered sparkle blocks. Example:

```yaml
sparkleBlocks:
  - white_wool
  - orange_wool
```