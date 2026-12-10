# Pomotimer

A Pomodoro timer built with pure Java Swing — no external dependencies — featuring a hand-drawn seven-segment display and a color theme for each mode.

| Pomodoro | Short Break | Long Break |
|:---:|:---:|:---:|
| ![Pomodoro mode](docs/images/pomodoro.png) | ![Short break mode](docs/images/short-break.png) | ![Long break mode](docs/images/long-break.png) |

## Features

- **Three modes**: Pomodoro (25 min), Short Break (5 min) and Long Break (15 min).
- **Seven-segment display** drawn with Java2D: slanted segments, soft glow, "ghost" unlit segments and a blinking colon while running.
- **One theme per mode**: classic black and white, phosphor green and amber over night purple, with a smooth fade between them.
- **Automatic cycle**: when time is up it beeps and moves to the next mode; every 4th focus session is followed by a long break.
- **Drift-free timer**: remaining time is computed from the end instant, not by counting ticks.
- **Progress bar** in the header and remaining time in the window title.
- **Tasks**: add, check off and remove tasks for the session.
- **Keyboard shortcut**: <kbd>Space</kbd> starts and pauses the timer.

> The UI is in Brazilian Portuguese.

## Requirements

- JDK 20 or newer

## Running

**IntelliJ IDEA**: open the project and run `org.example.Main`.

**Command line**:

```bash
javac -d out src/main/java/org/example/*.java
java -cp out org.example.Main
```

**Maven**:

```bash
mvn package
java -jar target/pomotimer-1.0-SNAPSHOT.jar
```

## Project structure

| Class | Responsibility |
|---|---|
| `Main` | Starts the window on the Swing event thread |
| `JanelaPomodoro` | Main window: builds the layout and wires everything together |
| `Modo` | The three modes with name, duration, message and palette |
| `Cronometro` | Drift-free countdown with pause and progress |
| `SessaoPomodoro` | Focus → short break → … → long break cycle |
| `DisplayDigital` | Seven-segment display rendering |
| `Paleta`, `TransicaoDePaleta` | Mode colors and the animated transition between them |
| `Tema` | Font selection and rendering hints |
| `PainelFundo`, `Cabecalho`, `PainelCartao`, `BotaoIniciar`, `BotaoAba`, `PainelTarefas`, `LinhaTarefa`, `BotaoAdicionarTarefa`, `BarraDeRolagemDiscreta` | Custom-painted UI components |

## How the display works

Each digit is a 7-bit mask where bits 0–6 map to segments `a`–`g`:

```
 aaa
f   b
 ggg
e   c
 ddd
```

Segments are hexagonal `Path2D` shapes drawn at a fixed "natural" size, then scaled to fit the component and slanted with a shear transform. Lit segments get a soft glow by stroking the shape with a wide, low-alpha `BasicStroke` before filling it.
