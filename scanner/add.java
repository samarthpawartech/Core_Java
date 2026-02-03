import java.util.Scanner;
public class add {
    public static void main(String []args)
    {
        int a,b,c;
        System.out.println("Enter A Two Numbers:");
        Scanner sc = new Scanner(System.in);
    
        a= sc.nextInt();
        b= sc.nextInt();
        sc.close();

        c=a+b;

        System.out.println("Addition is:"+c);
    }

}
