# Petri Lab

## 1. What the program does

Five microbes from two species start in a dish with twelve slots. Each tick, living microbes spend energy according to their size. Those with at least 80 energy left divide, and those that run out die. The program prints the dish before removing dead microbes so each death is visible.

[UML class diagram](docs/classes.png) · [Edit in draw.io](docs/classes.drawio) · [PlantUML source](docs/classes.puml)

## 2. Compile and run

Use a JDK version 17 or newer. From the project root, run these commands in a terminal.

```sh
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

The four source files have no package declaration. No external libraries are required.

## 3. Results

On tick 1, Sultan spends 3 energy, reaches 80 and divides. Paradox dies in the same tick. Feeding the colony before tick 3 lets Luna divide too. At the end of tick 8, six microbes are alive. Zet leads with 46 energy and the average is 32.7.

<details>
<summary>Main output from the initial state through tick 8</summary>

![Main output: initial state, division, death and feeding](docs/screenshots/main1.png)
![Main output: ticks 4–7](docs/screenshots/main2.png)
![Main output: tick 8 and the final statistics](docs/screenshots/main3.png)

</details>

The test run in IntelliJ IDEA passed all 39 checks. It covers 18 normal cases, 12 boundary cases and 9 invalid cases.

<details>
<summary>PetriTests output with all 39 checks passing</summary>

![Test output: normal cases, boundary cases and first invalid cases](docs/screenshots/tests1.png)
![Test output: remaining cases and the final result, 39 passed and 0 failed](docs/screenshots/tests2.png)

</details>

## 4. Design decisions

**Why are there no setters for species, energy or generation?**

A microbe keeps its species for life. Energy changes through eating, living and dividing. A new microbe starts in generation 1, and division sets the daughter's generation from its parent. Public setters would let a caller skip these rules.

**Why does tick save the original count?**

Adding a daughter changes the count while the loop is running. The saved value limits both loops to the microbes present at the start. A daughter has at most 50 energy and cannot divide immediately, but checking her again would do extra work. The same loop will still give newborns their first turn on the next tick if the threshold changes later.

## 5. A bug found during testing

A separate check of the expression `Math.min(100, energy + food)` exposed an overflow. With 80 energy and `Integer.MAX_VALUE` units of food, the sum became -2147483569 before the minimum was taken. The final `eat` method compares the portion with `100 - energy` first. It adds only when the sum is safe. The test called "Large meal cannot overflow" checks this case.
