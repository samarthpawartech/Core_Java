class add{
    void fun1(int a, int b) {
        System.out.println("Sum of two integers: " + (a + b));
    }
    void fun1(double a, double b) {
        System.out.println("Sum of two doubles: " + (a + b));
    }
}
public class polymorphism1 {
    public static void main(String[] args) {
        add obj = new add();
        obj.fun1(10, 20); // Calls the first method
        obj.fun1(10.5, 20.5); // Calls the second method
    }
}