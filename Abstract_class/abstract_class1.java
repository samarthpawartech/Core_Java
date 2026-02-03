abstract class samarth
{
    int x;
    int y;
    void display()
    {
        System.out.println("This is an abstract class");
    }
}
class samarth1 extends samarth
{
    void show()
    {
        System.out.println("This is a concrete class");
    }
    @Override
    void display() {
        
        
    }
}
public class abstract_class1 {
    public static void main(String[] args) {
        samarth1 obj = new samarth1();
        obj.show();
        obj.display();
    }
}