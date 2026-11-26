# ME Output Rate

Sets the refresh time that newly placed GregTech **Output Bus (ME)** and **Output Hatch (ME)** machines start with,
for Minecraft 1.7.10 / GT New Horizons.

GregTech lets you set each ME output bus or hatch's refresh time in its GUI: how often it pushes its cached contents
into the ME network. Every new one starts at 2 seconds. This mod lets you pick that starting value, with a command in
game or in a config file.

**Server-side only.** The refresh time is stored and used by the server, so install the mod there. Clients don't need
it and can join with or without it. In singleplayer, put it in your own `mods` folder.

Requires a GregTech version with the refresh time setting (GTNH 2.9.1 and later). On older versions the mod loads
and does nothing.

## Download

Get the jar from the [Releases](../../releases) page and put it in your `mods` folder. Use the plain
`meoutputrate-<version>.jar`. The `-dev` and `-sources` jars are for developers.

## Config

`config/meoutputrate.cfg`:

| Option | Default | What it sets |
| --- | --- | --- |
| `outputBusSeconds` | 2 | Starting refresh time of a newly placed Output Bus (ME), in seconds |
| `outputHatchSeconds` | 2 | Starting refresh time of a newly placed Output Hatch (ME), in seconds |

Both default to 2 seconds (40 ticks), GregTech's own starting value, so installing the mod changes nothing until you
set a value. 2 seconds is also the lowest value GregTech accepts, so the starting value can only be made slower.

- Only machines placed after the change are affected. Ones already in the world keep their own setting.
- Placing a machine you broke earlier counts as a new placement, because GregTech doesn't keep the setting on the
  dropped item.
- Pasting settings with a data stick still applies the copied refresh time.
- You can still change any machine's refresh time in its GUI.

## Command

- `/meoutputrate` shows the current starting values.
- `/meoutputrate item <seconds>` sets the Output Bus (ME) value.
- `/meoutputrate fluid <seconds>` sets the Output Hatch (ME) value.
- `/meoutputrate both <seconds>` sets both.
- `/meoutputrate reload` re-reads the config file, so edits made by hand apply without a restart.

A value set with the command is saved to the config file right away, so it stays after a restart.

On a server it needs operator rights. In singleplayer the world's owner can always use it, even with cheats off.

## How it works

GregTech calls `initDefaultModes` on a machine only when it is placed, never when a saved one loads. A late mixin on
`CommonMetaTileEntity.initDefaultModes` sets the starting refresh time on ME output buses and hatches right after
that call.

## Building

The GTNH buildscript needs JDK 25 to run Gradle (the mod itself targets Java 8):

```
./gradlew build
```

The jar version comes from the git tag.

## License

LGPL-3.0, see [LICENSE](LICENSE).
