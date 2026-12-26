# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Overview

Study repo for *Effective Java* (Korean notes in comments). Plain IntelliJ IDEA module (`EffectiveJava.iml`, language level JDK 1.8). There is no Gradle/Maven build, no test framework and no lint config.

## Running code

Each example is a standalone class with its own `main`. Run it from IntelliJ, or from the shell:

```
javac -encoding UTF-8 -d out src/chaptor01/item01/mainpoint/staticFactoryMethod02/*.java
java -cp out chaptor01.item01.mainpoint.staticFactoryMethod02.StaticFactoryMethod02
```

Compile the whole package directory, since examples within a folder depend on each other. Keep code Java 8 compatible.

## Layout

`src/chaptor<NN>/item<NN>/{contents,mainpoint}/<topic>/` (note the `chaptor` spelling, which is used in every package name).

- `mainpoint/`: the item's core examples, with variants side by side (for example `blogVersion` vs `eduVersion` builders, `staticFactoryMethod01`–`05`).
- `contents/`: supporting material and related patterns (flyweight, reflection, varargs, builder before/after).

`chaptor01` is the book's chapter 2 (items 1–9) and `chaptor02` is chapter 3 (items 10–14). Each item has a Korean `README.md` (summary, key points, example table); update it when examples change.

From item03 on, `mainpoint/` code with `TODO` comments is an exercise for the user: the flaws in it (broken `equals`, shared array in `clone`, overflow in `compareTo`, and so on) are intentional. Do not fix or fill them in unless asked. `contents/` examples are meant to be complete and runnable, except the item03 skeletons that still carry `TODO`s.

Each topic folder is a self-contained package. Types such as `HelloService` or `Builder` are deliberately redefined in different folders, so do not merge or share them across folders.

`web/WEB-INF` is an IDE-generated web facet; ignore it.
