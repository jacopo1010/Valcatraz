# Valcatraz

First of all, Valcatraz is an idea: a sort of pilot project aimed at covering all aspects of Object-Oriented Programming (OOP). In fact, through it, you will be able to observe the most important patterns (both GRASP and GoF). This project was created primarily to help me practice programming: since I am a Computer Science student, you will notice that the way I code is very simple, structured, and academic.

It is inspired by games like Minecraft, Hytale and No Man's Sky.

## The game

Valcatraz is an exploration game that slowly turns into a city builder. It takes place on land, not in space, and its essence is **freedom**: you explore, gather resources, craft tools, unlock projects, and build your own place piece by piece, until it becomes a city with your own laws.

There is no "house" in the code: there are only pieces (a wall, a door, a floor), and the house is what you make out of them.

It is not meant to be a finished product. It will have very few blocks, items and creatures, just enough to give the idea. What matters is that adding or removing one should be easy.

## A project to learn from

Valcatraz is also meant to be an example and a guide for anyone studying software design. Patterns are often explained with tiny examples that have nothing to do with each other: here you can see them working together in the same project, each one solving a real problem of the game.

It is built in small steps, and the commit history is part of the guide: it shows the first attempts, the mistakes and the refactoring that followed, not just the final result.

The goal is to show that something simple, if well designed, can become something nice.

## My Approach

- **Layer by layer.** First the basic logic, playable from the terminal. Everything else is built on top of it.
- **The core knows nobody.** The game logic must not depend on the graphics, the database or the network. They depend on it.
- **As few frameworks as possible.** I want to build the modules myself, to see what is behind the tools we use every day. External libraries are only for what I really cannot write, like the graphics.
- **Patterns only when they solve a problem** I actually have.

Some of what you can already find in the code:

| Idea | Where |
|---|---|
| Command | `comandi`: every player action is an object |
| Factory | `FabbricaDiComandi`: turns the typed text into a command |
| Information Expert | `ElementoNaturale` and `Personaggio` handle their own damage |
| Creator | `Mondo` creates what it contains |
| Low coupling | `IO`: the commands do not know they are talking to a terminal |

The code is written in Italian.

## How to play

You need Java 21.

```bash
./gradlew installDist
```

```bash
./app/build/install/app/bin/app
```

You start at (0, 0) with an axe in your hand, and there is a tree nearby.

| Command | What it does |
|---|---|
| `vai <direzione>` | take a step |
| `mena <direzione>` | hit what is in front of you |
| `prendi <nome>` | pick up items from the ground, e.g. `prendi legno` |
| `inventario` | show your backpack and the tool in your hand |
| `fine` | end the game |

The directions are `nord`, `sud`, `est` and `ovest`.

## Roadmap

**The game**

- [x] Move around a world with obstacles
- [x] Tools that wear out and break
- [x] Cut down a tree, pick up the wood, check the backpack
- [ ] Build a piece by spending materials
- [ ] Tear it down and get the materials back
- [ ] Items on the ground have a position, and are attracted to you when you walk by
- [ ] Claim a territory with a special block
- [ ] Projects to unlock, and prefabricated structures made of many pieces
- [ ] The territory grows with your city, and you set its laws
- [ ] NPCs and creatures, each with its own behaviour

**Under the hood**

- [ ] Unit tests
- [ ] A random world generator
- [ ] A parser that reads a `.txt` file, written in a small language of its own, and generates a world from it
- [ ] A 2D interface with libGDX
- [ ] A small query library, similar to LINQ in .NET, as a Gradle subproject
- [ ] Saving games to a database with `java.sql`, behind clean interfaces
- [ ] Something over the network, using only the Java libraries
