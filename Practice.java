/*Rule: Don't look back at your code unless you're completely stuck.
Try to write the programs yourself.

Exercise 1 — Input + calculation

Write a program that:

Asks the user for two integers.
Stores them in a and b.
Prints:
their sum
their difference
their product
their quotient */


import java.util.*;
public class Practice{
public static void main(String []args){
    int a,b;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first digit:");
    a= sc.nextInt();
    System.out.println("Enter the second digit:");
    b = sc.nextInt();
    System.out.println("The sum is:"+(a+b));
    System.out.println("The difference:"+(a-b));
    System.out.println("The product is :"+(a*b));
    System.out.println("The quotient :"+(a/b));
    sc.close();

}
}