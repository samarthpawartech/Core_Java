class A
{
    A(int x)
    {
        System.out.println("A's constructor called with value: " + x);
    }

   
}

class B extends A
{
    B() {
        super(55);
        System.out.println("B is a child class");
    }
}

public class super_keyword {
    public static void main(String[] args) {
        B obj = new B();
        System.out.println(obj);
    }
}