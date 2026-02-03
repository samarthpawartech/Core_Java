import java.util.Scanner;
class A
{
int a,b,c,d;
void input()
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter A Numbers:");
a= sc.nextInt();
b= sc.nextInt();
sc.close();
}
}
class B extends A
{   
void input()
{
    c= a + b;
    System.out.println("Sum of A Numbers: " + c);
}
}
class C extends A
{
void input()
{
    d = a * b;
    System.out.println("Product of A Numbers: " + d);
}
}
public class Inheritance_Example_2
{
public static void main(String[] args)
{
    A obj1 = new A();
    B obj2 = new B();
    C obj3 = new C();
    
    obj1.input(); // Input for A
    obj2.input(); // Sum of A numbers
    obj3.input(); // Product of A numbers
}
}


