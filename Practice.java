

import java.util.*;
public class Practice{
public static void main(String []args){
    
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter any number from 1 to 4:");
    int n =sc.nextInt();
    switch(n){
        case 1:
            System.out.println("Sunday");
            break;
        case 2:
            System.out.println("Monday");
            break;
        case 3:
            System.out.println("Tuesday");
            break;
        case 4:
            System.out.println("Wednesday");
            break;
            default:
                System.out.println("Invalid");
    }
    
    
   //================================================================================== 
    /* 
    int a,b;
    System.out.println("Enter the first digit:");
    a= sc.nextInt();
    System.out.println("Enter the second digit:");
    b = sc.nextInt();
    System.out.println("The sum is:"+(a+b));
    System.out.println("The difference:"+(a-b));
    System.out.println("The product is :"+(a*b));
    System.out.println("The quotient :"+(a/b));
    */

//==========================================================================================================================
    sc.close();

}
}