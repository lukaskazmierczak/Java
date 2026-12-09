package assignments.ch5.section03;

import java.util.Scanner;


public class Fraction_Kazmierczak_Main {

    private static Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args) {
        Fraction a = new Fraction();
        Fraction b = new Fraction(4);
        Fraction c = new Fraction(3,4);
        Fraction d = new Fraction(c);

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);

        d = new Fraction(1, 3);

        Fraction sum = c.add(d);
        Fraction dif = c.subtract(d);
        Fraction pro = c.multiply(d);
        Fraction quo = c.divide(d);

        System.out.println("Now d = 1/3. Operators with c and d");
        System.out.println("sum = " + sum);
        System.out.println("dif = " + dif);
        System.out.println("pro = " + pro);
        System.out.println("quo = " + quo);

        System.out.println("Unary Operators");
        System.out.println("c.reciprocal() = " + c.reciprocal());
        System.out.println("c.asDecimal() = " + c.asDecimal());
        System.out.println("sum.asMixedFraction() = " + sum.asMixedFraction());

    }
}
