# Java Programming #

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)

This is my Java work from AP Computer Science A (2025–2026) and the CodeWizardsHQ classes I took in summer 2025, which is when I started learning Java. The projects below are in the same three groups as on my [portfolio site](https://lukaskazmierczak.github.io), and most of them run in your browser with the Run demo links.

## Probability & Simulation ##
*Quantum measurements are random, so I need to be able to simulate randomness and check if the results match what probability predicts.*

>[**Coin Toss & Dice Simulations**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch6/RollingDice_Kazmierczak.java)<br>
>*AP Computer Science A · Chapters 5–6 · Nov – Dec 2025*<br>
>Three short simulations that use `Math.random()`. The dice program adds up random rolls in a `rollDice` method and counts each total in an array where the index is the total. The coin flip uses a `CoinTossSimulator` class whose `toss()` method gives heads when `Math.random()` is under 0.5. The die program rolls a `Die` object, which has a 6 sided constructor and one where you pick the number of sides, until it gets three 2s in a row, then prints how many rolls that took.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/coin-toss-dice.html) · View code for [Dice](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch6/RollingDice_Kazmierczak.java) · [Coin toss](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section01/coinTossSimulator) · [Die simulator](https://github.com/lukaskazmierczak/Java/tree/main/src/assignments/ch5/section01/dieSimulator)<br>
>
><img src="images/java-rolling-dice.png" width="400" alt="Sample output of the dice simulation"><br>

## Algorithms & Number Theory ##
*Quantum computers could break a lot of today's encryption. That's why I've been working on algorithms and the number theory that encryption is built on.*

>[**Number Theory (Primes, GCD, Perfect Numbers & Pythagorean Triples)**](https://github.com/lukaskazmierczak/Java/tree/main/src/assignments/ch4)<br>
>*AP Computer Science A · Chapter 4 · Oct 2025*<br>
>Four programs from Chapter 4. Prime factorization goes through the divisors of the number, checks if each one is prime by adding up its divisors (a prime's divisors add up to 1 plus itself), divides it out, and counts repeats to get exponents like 360 = 2^3 * 3^2 * 5^1. GCD uses the Euclidean algorithm, replacing the pair with the second number and the remainder until the remainder is 0. The factors program uses nested loops to find the biggest prime and the biggest perfect number (a number equal to the sum of its other divisors) up to the number you type. Pythagorean triples tries every pair of legs up to 100 and keeps the ones where the hypotenuse is a whole number.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/prime-factorization-gcd.html) · View code for [Prime factorization](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/PrimeFactorization_Kazmierczak.java) · [GCD](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/GCD_Kazmierczak.java) · [Factors & perfect numbers](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/FunWithFactors3_Kazmierczak.java) · [Pythagorean triples](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/PythagoreanTriple_Kazmierczak.java)<br>
>
><img src="images/java-prime-factorization.png" width="400" alt="Sample output of the prime factorization program"><br>

>[**Hailstone Sequence**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/Hailstone_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 4 · Oct 2025*<br>
>A do-while loop applies the Collatz rule, halving even numbers and tripling odd numbers and adding 1, until it reaches 1 and counts the steps. Starting at 27 it takes 112. A while loop asks again if the starting number isn't positive. Nobody has proven that every starting number gets to 1, which is the Collatz conjecture.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/hailstone.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch4/Hailstone_Kazmierczak.java) · Type a starting number such as 27, then 1 to show each step or 2 to hide them<br>
>
><img src="images/java-hailstone.png" width="400" alt="Sample output of the hailstone sequence program"><br>

>[**Insertion Sort**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch8/InsertionSort_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 8 · Feb 2026*<br>
>Sorts an array of Strings with insertion sort. For each word, an inner loop uses `compareTo` to slide it left past any word that comes after it in alphabetical order. In my assignment answer I wrote that selection sort is easier but I like insertion sort more.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/insertion-sort.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch8/InsertionSort_Kazmierczak.java) · No typing needed<br>
>
><img src="images/java-insertion-sort.png" width="400" alt="Sample output of the insertion sort"><br>

>[**Magic Square**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch9/MagicSquare_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 9 · Feb 2026*<br>
>Builds an n by n magic square in a 2D array for any odd n. It puts 1 in the middle of the top row, then moves up and to the right for each next number, wrapping around the edges of the grid. If that square is already taken it goes down one square instead. For n = 5 every row, column and diagonal adds up to 65. It uses `hasNextInt()` to keep asking until you type a positive odd number.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/magic-square.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch9/MagicSquare_Kazmierczak.java) · Type an odd number such as 5<br>
>
><img src="images/java-magic-square.png" width="400" alt="Sample output of the Magic Square generator"><br>

>[**Recursive Flood Fill**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch10/Recursion2D_Kazmierczak.java)<br>
>*AP Computer Science A · Chapter 10 · Mar 2026*<br>
>A recursive `fill` method changes a cell to the new color, then calls itself on the cells to the right, below, left and above. An `isValid` method checks that each neighbor is inside the grid, and the recursion stops at cells that aren't the old color. The demo turns every 'b' connected to row 0, column 1 into 't' and prints the grid before and after.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/flood-fill.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch10/Recursion2D_Kazmierczak.java) · No typing needed<br>
>
><img src="images/java-flood-fill.png" width="400" alt="Sample output of the recursive flood fill"><br>

## Coding Foundations ##
*Research code has to actually work, and it's the basics like planning a program, using classes and testing that make that happen.*

>[**Rock, Paper, Scissors**](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/RockPaperScissors.java)<br>
>*CodeWizardsHQ · Java I · Jun 2025*<br>
>Two computer players play 5 rounds, then tiebreaker rounds in a while loop until one is ahead. `getChoice()` picks from a String array with `Math.random()`, `getWinner()` compares the two moves, and the printing is split into small static methods.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/rock-paper-scissors-java.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/RockPaperScissors.java) · No typing needed<br>
>
><img src="images/java-rock-paper-scissors.png" width="400" alt="Sample output of Rock, Paper, Scissors"><br>

>[**Emoji Battle**](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/EmojiBattle.java)<br>
>*CodeWizardsHQ · Java II · Jul 2025*<br>
>A wizard and a demon fight for 3 rounds, and a random 0 or 1 decides who attacks each turn. `Character` is an abstract class with an abstract `attack()` method, and `Wizard` and `Demon` extend it with their own attacks. Those two, plus `Location` and `ScoreBoard`, implement a `Describable` interface.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/emoji-battle.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/CodeWizards_Projects/EmojiBattle.java) · No typing needed<br>
>
><img src="images/java-emoji-battle.png" width="400" alt="Sample output of Emoji Battle"><br>

>[**Fraction Class**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section03/Fraction.java)<br>
>*AP Computer Science A · Chapter 5 · Nov 2025*<br>
>A `Fraction` class with four constructors (default, whole number, numerator and denominator, and a copy constructor), getters and setters, and methods to add, subtract, multiply, divide, flip, and turn it into a decimal or a mixed number. Add, subtract, multiply and divide reduce the answer by looping down from the denominator to find a number that divides both. The test program uses 3/4 and 1/3.<br>
>[Run demo](https://lukaskazmierczak.github.io/run/fraction-class.html) · View code for [Fraction class](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section03/Fraction.java) · [Test program](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch5/section03/Fraction_Kazmierczak_Main.java) · No typing needed<br>
>
><img src="images/java-fraction.png" width="400" alt="Sample output of the Fraction class"><br>

>[**Spiral Bug**](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch13/SpiralBug.java)<br>
>*AP Computer Science A · Chapter 13 · Mar 2026*<br>
><img align="left" width="90" height="81.25" alt="SpiralBug_fast" src="https://github.com/user-attachments/assets/c77897e2-921d-4fca-b2b2-46725ea3665d" />
>`SpiralBug` extends GridWorld's `Bug` class and overrides `act()`. It counts its steps on the current side, and when it reaches the limit or can't move it turns and makes the next side one step longer, so its path spirals outward.<br>
>[Watch](https://lukaskazmierczak.github.io/run/spiralbug.html) · [View code](https://github.com/lukaskazmierczak/Java/blob/main/src/assignments/ch13/SpiralBug.java) (GridWorld opens a desktop window, so the demo is a recording)<br>
<br>

**Courses** <br>
CodeWizardsHQ Java I and Java II (summer 2025) and AP Computer Science A (2025–2026). All my AP CSA work, chapters 1 to 13, is in [src/assignments](https://github.com/lukaskazmierczak/Java/tree/main/src/assignments). I wrote everything in IntelliJ, and the online demos run on OnlineGDB. <br>


**Fall 2026 update** <br>
In Fall 2026 I archived this coursework onto GitHub, using an AI assistant for formatting, writing help and code cleanup. All underlying projects and code are my own work.
