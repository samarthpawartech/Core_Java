class samarth {
    void display() {
        System.out.println("This is the parent class method.");
    }
}
class samarthChild extends samarth {
    void display() {
        System.out.println("This is the child class method.");
    }
}
public class function_overriding2 {
    public static void main(String[] args) {
        samarth s = new samarthChild();
        s.display();
    }
}
