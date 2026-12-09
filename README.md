# Java Programming #

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)

<br>
**Overview** <br>
This repo has the Java assignments and projects I did on my own for AP Computer Science A (2025–2026) and in CodeWizardsHQ classes in summer 2025, which is when I started learning Java. I grouped the highlights by the skills they build for my quantum key distribution research, which are probability and simulation, algorithms and number theory, and general programming.

▶ A lot of these programs run right in your browser. Look for the **Run demo** links below, or check out my [portfolio site](https://lukaskazmierczak.github.io).

## Probability & Simulation ##
*Quantum measurements are random, so I need to be able to simulate randomness and check if the results match what probability predicts.*

>[**Coin Toss & Dice Simulations**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch6/RollingDice_Kazmierczak.java)<br>
>*AP Computer Science A · Chapters 5–6 · Nov – Dec 2025*<br>
>Three short simulations. One rolls dice and counts every total, one flips a coin and counts heads and tails, and one rolls a `Die` object until it lands on 2 three times in a row. They show how results even out over lots of trials, and how long it can take for a rare streak to happen.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/coin-toss-dice.html) · View code for [Dice](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch6/RollingDice_Kazmierczak.java) · [Coin toss](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section01/coinTossSimulator) · [Die simulator](https://github.com/lukaskazmierczak/Java/tree/main/src/assignments/ch5/section01/dieSimulator)<br>
>
><img src="images/java-rolling-dice.png" width="400" alt="Sample output of the dice simulation"><br>

## Algorithms & Number Theory ##
*Quantum computers could break a lot of today's encryption. That's why I've been working on algorithms and the number theory that encryption is built on.*

>[**Number Theory (Primes, GCD, Perfect Numbers & Pythagorean Triples)**](https://github.com/lukaskazmierczak/Java/tree/main/src/assignments/ch4)<br>
>*AP Computer Science A · Chapter 4 · Oct 2025*<br>
>Four short programs about whole numbers. One breaks any number into its prime factors in exponent form (like 360 = 2^3 * 3^2 * 5^1), one finds the greatest common divisor of two numbers with the Euclidean algorithm, one finds the biggest prime and perfect number up to a number you pick, and one lists every Pythagorean triple with both legs up to 100. This is the same kind of number theory that encryption like RSA is built on.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/prime-factorization-gcd.html) · View code for [Prime factorization](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/PrimeFactorization_Kazmierczak.java) · [GCD](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/GCD_Kazmierczak.java) · [Factors & perfect numbers](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/FunWithFactors3_Kazmierczak.java) · [Pythagorean triples](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/PythagoreanTriple_Kazmierczak.java)<br>
>
><img src="images/java-prime-factorization.png" width="400" alt="Sample output of the prime factorization program"><br>

>[**Hailstone Sequence**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/Hailstone_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 4 · Oct 2025*<br>
>Follows the hailstone (Collatz) rule, where you halve even numbers and triple odd numbers and add one. It keeps going until the number gets to 1, then tells you how many steps it took. The Collatz conjecture says every starting number gets to 1, but no one has proven it, so this program tests an open math problem with real numbers. If you type a number that isn't positive, it asks again.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/hailstone.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/Hailstone_Kazmierczak.java) · Type a starting number such as 27, then 1 to show each step or 2 to hide them<br>
>
><img src="images/java-hailstone.png" width="400" alt="Sample output of the hailstone sequence program"><br>

>[**Insertion Sort**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch8/InsertionSort_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 8 · Feb 2026*<br>
>Sorts a list of words in alphabetical order using insertion sort, sliding each word left until it's in the right spot. It's a simple example of how the way you design an algorithm affects how fast it runs.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/insertion-sort.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch8/InsertionSort_Kazmierczak.java) · No typing needed<br>
>
><img src="images/java-insertion-sort.png" width="400" alt="Sample output of the insertion sort"><br>

>[**Magic Square Generation Algorithm**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch9/MagicSquare_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 9 · Feb 2026*<br>
>I wrote an algorithm that builds an odd-sized magic square in a 2D array, where every row, column and diagonal adds up to the same number. It keeps track of where each number goes, wraps around the edges of the grid, and asks again if you don't type a positive odd number.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/magic-square.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch9/MagicSquare_Kazmierczak.java) · Type an odd number such as 5<br>
>
><img src="images/java-magic-square.png" width="400" alt="Sample output of the Magic Square generator"><br>

>[**Recursive Flood Fill (2D Grid Algorithm)**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch10/Recursion2D_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 10 · Mar 2026*<br>
>Uses recursion to find a connected area of a 2D grid and fill it in, checking the edges of the grid as it goes. The output shows the grid before and after the fill.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/flood-fill.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch10/Recursion2D_Kazmierczak.java) · No typing needed<br>
>
><img src="images/java-flood-fill.png" width="400" alt="Sample output of the recursive flood fill"><br>

## General Programming Foundations ##
*Research code has to actually work, and it's the basics like planning a program, using classes and testing that make that happen.*

>[**Rock, Paper, Scissors (Best-of-5 Simulation)**](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/RockPaperScissors.java)<br>
>*CodeWizardsHQ · Java I · Jun 2025*<br>
>Two computer players play a best-of-5 match, with tiebreaker rounds until someone is ahead. I split the program into methods, picked moves at random from an array, and used loops and if-statements to decide each round and keep score.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/rock-paper-scissors-java.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/RockPaperScissors.java) · No typing needed<br>
>
><img src="images/java-rock-paper-scissors.png" width="400" alt="Sample output of Rock, Paper, Scissors"><br>

>[**Emoji Battle (Object-Oriented Battle Simulation)**](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/EmojiBattle.java)<br>
>*CodeWizardsHQ · Java II · Jul 2025*<br>
>A wizard and a demon battle for 3 rounds, with a random coin flip deciding who attacks each turn and a scoreboard keeping track. I used object-oriented design, with an abstract `Character` class that keeps health and attack values private, `Wizard` and `Demon` subclasses that override `attack()`, a shared `Describable` interface, and a `ScoreBoard` class made from character objects.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/emoji-battle.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/EmojiBattle.java) · No typing needed<br>
>
><img src="images/java-emoji-battle.png" width="400" alt="Sample output of Emoji Battle"><br>

>[**Fraction Class**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section03/Fraction.java)<br>
>*AP Computer Science A · Chapter 5 · Nov 2025*<br>
>I wrote a `Fraction` class with constructors, getters and setters, and methods to add, subtract, multiply, divide, flip a fraction and turn it into a decimal or a mixed number. Answers get reduced to lowest terms. The demo tests it with 3/4 and 1/3.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/fraction-class.html) · View code for [Fraction class](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section03/Fraction.java) · [Test program](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section03/Fraction_Kazmierczak_Main.java) · No typing needed<br>
>
><img src="images/java-fraction.png" width="400" alt="Sample output of the Fraction class"><br>

>[**Spiral Bug (Object-Oriented Movement Algorithm)**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch13/SpiralBug.java)<br>
>*AP Computer Science A · Chapter 13 · Mar 2026*<br>
><img align="left" width="90" height="81.25" alt="SpiralBug_fast" src="https://github.com/user-attachments/assets/c77897e2-921d-4fca-b2b2-46725ea3665d" />
>I extended GridWorld's Bug class so the bug moves in a growing spiral. It uses inheritance, method overriding and keeping track of the bug's state to make the pattern.<br>
>[Watch](https://lukaskazmierczak.github.io/run/spiralbug.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch13/SpiralBug.java) (GridWorld opens a desktop window, so the demo is a recording)<br>
<br>

**Courses** <br>
CodeWizardsHQ Java I & Java II (summer 2025) <br>
AP Computer Science A (2025–2026), Chapters 1–13, from intro exercises to classes, arrays, sorting, 2D arrays, recursion and inheritance. All my coursework is in [src/assignments](https://github.com/lukaskazmierczak/Java/tree/main/src/assignments). <br>

**Technologies** <br>
I wrote everything in Java using IntelliJ IDEA, and the online demos run on OnlineGDB. <br>


**Fall 2026 update** <br>
In Fall 2026 I went back through my old coursework, imported the code from my coursework repos into GitHub and cleaned it up. I used an AI assistant to help fix bugs, write these descriptions and set up the run links. The original programs are my own work from the classes listed above.
