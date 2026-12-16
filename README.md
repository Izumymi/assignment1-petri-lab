# Petri Lab

## 1. What the program does

The simulation starts with five microbes from two species in a dish with 12 slots. On each tick, living microbes use energy based on their size. A microbe dies when its energy reaches zero and can divide if it has at least 80 energy left after using energy. The program shows the result of each tick before removing dead microbes.

[UML class diagram](docs/classes.png)

## 2. Compile and run

Use JDK 17 or newer. From the project folder, run:

```sh
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

No external libraries are required.

## 3. Results

Sultan divides on tick 1, and Paradox dies on the same tick. The colony is fed before tick 3, and Luna divides on that tick. After tick 8, six microbes are alive. Zet has the most energy at 46, and the average is 32.7.

### Main

![Initial state and ticks 1 to 3](docs/screenshots/main1.png)
![Ticks 4 to 7](docs/screenshots/main2.png)
![Tick 8 and final statistics](docs/screenshots/main3.png)

### PetriTests

All 39 checks passed in IntelliJ IDEA. The tests cover 18 normal cases, 12 boundary cases, and 9 invalid cases.

![First part of the test output](docs/screenshots/tests1.png)
![Remaining checks and final result](docs/screenshots/tests2.png)

## 4. Design decisions

**Why are there no setters for species, energy, or generation?**

The constructor sets the species once. Energy changes through `eat()`, `live()`, and `divide()`. When a microbe divides, its daughter starts one generation later than its parent. Keeping these fields private and leaving out setters prevents outside code from bypassing those rules.

**Why does `tick()` save the original count?**

Adding a daughter increases `count`. The two loops use `before` so they only process the microbes that were in the dish at the start of the tick. A daughter starts with at most 50 energy and cannot divide immediately. Using `before` keeps it out of the current tick's division loop, so it takes its first turn on the next tick.

### A problem during testing

PowerShell could not find `javac` or `java` on my laptop. I opened the project in IntelliJ IDEA and ran `Main` and `PetriTests` using the Java runtime configured in the IDE. Both runs completed successfully, and I took the screenshots shown above.

## 5. AI Use

- **Tool** : ChatGPT
- **What for** : Help with the Java implementation, explanations of integer overflow, `isBlank()`, and `Double.NaN` checks, review of edge cases, and drafting this README.
- **Parts touched** : `Microbe.java`, including `eat()`, `PetriDish.java`, `Main.java`, and `PetriTests.java`. I ran the program and tests in IntelliJ IDEA and took the screenshots. All 39 tests passed.
