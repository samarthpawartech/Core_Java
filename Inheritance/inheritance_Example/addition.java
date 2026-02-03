import java.util.Scanner;
class A
{
    int a, b, c;
    void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        a = sc.nextInt();
        b = sc.nextInt();
        sc.close();
    }
}
class B extends A
{
    void add()
    {
        c = a + b;
        System.out.println("Sum is: " + c);
    }
}
public class addition
{
    public static void main(String[] args)
    {
        B b1 = new B();
        b1.input();
        b1.add();
    }
}