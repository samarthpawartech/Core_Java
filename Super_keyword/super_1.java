class samarth
{
    samarth(int a) {
        System.out.println(a);
        System.out.println("Constructor of samarth class");
    }
}
class sarita extends samarth
{
    sarita() {
        super(55); 
        System.out.println("Constructor of sarita class");
    }
}
public class super_1 {
    public static void main(String[] args) {
        sarita s = new sarita();
        System.out.println(s);
        
    }
}