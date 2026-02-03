import java.util.Scanner;

class addition
{
    public static void main(String[] args)
 {
     int a;
     int b;
     int c;
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter first number:");
        a = sc.nextInt();
        System.out.println("Enter second number:");
        b = sc.nextInt();
        c = a + b;  
        System.out.println("The sum of " + a + " and " + b + " is: " + c);
        sc.close();
 }
}