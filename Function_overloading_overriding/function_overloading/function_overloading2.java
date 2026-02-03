import java.util.Scanner;
class add
{
    int result;

    add(int a, int b)
    {
        result = a + b;
    }
    add(int a, int b, int c)
    {
        result = a + b + c;
    }
}
class add1 extends add
{
    add1(int a, int b, int c)
    {
        super(a, b, c);
    }
}
public class function_overloading2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int p = sc.nextInt();
        int q = sc.nextInt();
        int r = sc.nextInt(); 
        add a1 = new add(p, q);
        System.out.println(a1.result);
        add1 a2 = new add1(p, q, r);
        System.out.println(a2.result);
        sc.close();
        System.out.println("End of program");
    }
}