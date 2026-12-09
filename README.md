# Java Programming #

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)

<br>
**Overview** <br>
This repository contains a collection of Java programming assignments and projects I completed independently during AP Computer Science A (2025–2026) as well as in CodeWizardsHQ classes the summer of 2025, where I began learning Java. The highlights below are grouped by the skills they build for my research in quantum key distribution: probability and simulation, algorithms and number theory, and general programming foundations.

▶ Several of these programs run right in the browser. Look for the **Run demo** links below, or visit my [portfolio site](https://lukaskazmierczak.github.io).

## Probability & Simulation ##
*Modeling randomness and comparing results over many trials with what probability predicts, the same approach used to analyze quantum measurements.*

>[**Coin Toss & Dice Simulations**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch6/RollingDice_Kazmierczak.java)<br>
>*AP Computer Science A · Chapters 5–6 · Nov – Dec 2025*<br>
>Simulates coin flips and dice rolls with random numbers and tallies the outcomes, showing classical randomness and how probability distributions take shape over many trials.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/coin-toss-dice.html) · View code: [Dice](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch6/RollingDice_Kazmierczak.java) · [Coin toss](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section01/coinTossSimulator)<br>
>
><img src="images/java-rolling-dice.png" width="400" alt="Sample output of the dice simulation"><br>

>[**Die Simulator**](https://github.com/lukaskazmierczak/Java/tree/main/src/assignments/ch5/section01/dieSimulator)<br>
>*AP Computer Science A · Chapter 5 · Nov 2025*<br>
>A `Die` class with any number of sides rolls until it lands on 2 three times in a row, then reports the total rolls and how many 2s came up, which can be compared with the one-in-six expected from a fair die. Demonstrates classes, constructors, random numbers, and loop conditions.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/die-simulator.html) · View code: [Die class](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section01/dieSimulator/Die.java) · [Simulation](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section01/dieSimulator/Die_Main1.java) · No typing needed<br>
>
><img src="images/java-die-simulator.png" width="400" alt="Sample output of the die simulator"><br>

## Algorithms & Number Theory ##
*Reasoning about step-by-step procedures, their efficiency, and mathematical structure, including the number theory behind classical encryption that quantum key distribution is designed to strengthen.*

>[**Prime Factorization & GCD**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/PrimeFactorization_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 4 · Oct 2025*<br>
>Factors any whole number into primes in exponent form (for example 360 = 2^3 * 3^2 * 5^1) and finds the greatest common divisor of two numbers with the Euclidean algorithm. Connects number theory to the foundations of cryptography, such as RSA encryption.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/prime-factorization-gcd.html) · View code: [Prime factorization](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/PrimeFactorization_Kazmierczak.java) · [GCD](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/GCD_Kazmierczak.java)<br>
>
><img src="images/java-prime-factorization.png" width="400" alt="Sample output of the prime factorization program"><br>

>[**Hailstone Sequence**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/Hailstone_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 4 · Oct 2025*<br>
>Follows the hailstone (Collatz) rule, halving even numbers and tripling odd numbers plus one, until the sequence reaches 1, then reports its length. The Collatz conjecture says every starting number reaches 1 but has never been proven, so the program tests an open question against data. If the starting number is not positive, the program asks again.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/hailstone.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/Hailstone_Kazmierczak.java) · Type a starting number such as 27, then 1 to show each step or 2 to hide them<br>
>
><img src="images/java-hailstone.png" width="400" alt="Sample output of the hailstone sequence program"><br>

>[**Insertion Sort**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch8/InsertionSort_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 8 · Feb 2026*<br>
>Sorts a list of words alphabetically with insertion sort, sliding each word left until it is in place. Demonstrates algorithm design and the classical sorting fundamentals behind computational efficiency.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/insertion-sort.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch8/InsertionSort_Kazmierczak.java) · No typing needed<br>
>
><img src="images/java-insertion-sort.png" width="400" alt="Sample output of the insertion sort"><br>

>[**Magic Square Generation Algorithm**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch9/MagicSquare_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 9 · Feb 2026*<br>
>Implemented an iterative algorithm to construct an odd-order magic square using a two-dimensional Java array. Demonstrates algorithmic problem-solving through coordinate tracking, conditional logic, boundary handling, and nested data structures. If the input is not a positive odd number, the program asks again.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/magic-square.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch9/MagicSquare_Kazmierczak.java) · Type an odd number such as 5<br>
>
><img src="images/java-magic-square.png" width="400" alt="Sample output of the Magic Square generator"><br>

>[**Recursive Flood Fill — 2D Grid Algorithm**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch10/Recursion2D_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 10 · Mar 2026*<br>
>Implemented a recursive flood-fill algorithm in Java to identify and modify connected regions within a two-dimensional array. Demonstrates recursive problem-solving, grid traversal, boundary checking, and conditional logic. The output labels the grid before and after the fill.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/flood-fill.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch10/Recursion2D_Kazmierczak.java) · No typing needed<br>
>
><img src="images/java-flood-fill.png" width="400" alt="Sample output of the recursive flood fill"><br>

## General Programming Foundations ##
*Program design, object-oriented structure, and testing: the habits behind writing reliable research code.*

>[**Rock, Paper, Scissors — Best-of-5 Simulation**](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/RockPaperScissors.java)<br>
>*CodeWizardsHQ · Java I · Jun 2025*<br>
>Simulates a best-of-5 match between two computer players, adding tiebreaker rounds until one player leads. Demonstrates breaking a program into static methods, random selection from an array, conditional logic to decide each round, and loop-based score tracking.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/rock-paper-scissors-java.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/RockPaperScissors.java) · No typing needed<br>
>
><img src="images/java-rock-paper-scissors.png" width="400" alt="Sample output of Rock, Paper, Scissors"><br>

>[**Emoji Battle — Object-Oriented Battle Simulation**](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/EmojiBattle.java)<br>
>*CodeWizardsHQ · Java II · Jul 2025*<br>
>A turn-based battle between a wizard and a demon over 3 rounds, where a random coin flip decides who attacks each turn and a scoreboard tracks the series. Demonstrates object-oriented design: an abstract `Character` class with encapsulated health and attack values, `Wizard` and `Demon` subclasses that override `attack()`, a shared `Describable` interface used polymorphically, and a `ScoreBoard` class built from character objects.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/emoji-battle.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/EmojiBattle.java) · No typing needed<br>
>
><img src="images/java-emoji-battle.png" width="400" alt="Sample output of Emoji Battle"><br>

>[**Spiral Bug — Object-Oriented Movement Algorithm**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch13/SpiralBug.java)<br>
>*AP Computer Science A · Chapter 13 · Mar 2026*<br>
><img align="left" width="90" height="81.25" alt="SpiralBug_fast" src="https://github.com/user-attachments/assets/c77897e2-921d-4fca-b2b2-46725ea3665d" />
>Extended Java's GridWorld Bug class to implement a custom spiral movement algorithm. Demonstrates inheritance, method overriding, state management, conditional logic, and iterative pattern generation.<br>
>[Watch](https://lukaskazmierczak.github.io/run/spiralbug.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch13/SpiralBug.java) (GridWorld opens a desktop window, so the demo is a recording)<br>
<br>

**Courses** <br>
CodeWizardsHQ: Java I & Java II (summer 2025) <br>
AP Computer Science A (2025–2026): Chapters 1–13, from introductory exercises through classes, arrays, sorting, two-dimensional arrays, recursion, and inheritance. All coursework is in [src/assignments](https://github.com/lukaskazmierczak/Java/tree/main/src/assignments). <br>

**Technologies** <br>
Language: Java <br>
Development environment: IntelliJ IDEA <br>
Online demos: OnlineGDB <br>
