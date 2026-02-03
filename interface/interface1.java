interface interface3 {
    void fun();
static void fun2()
{
    System.out.println("It is in parent interface");
};
}
interface interface0 {
void fun();
static void fun2()
{
   System.out.println("It is in second Parent interface");
}
} 
interface Innerinterface1 extends interface3, interface0 {
    void fun3();
    static void fun4() {
        System.out.println("It is in child interface");
    }  
}
public class interface1
{
public static void main(String []args)
{
Innerinterface1 I1 = new Innerinterface1() {
    public void fun() {
        System.out.println("It is in fun method of interface3");
    }
    public void fun3() {
        System.out.println("It is in fun3 method of Innerinterface1");
    }
}; // Added semicolon to end the statement

I1.fun();
I1.fun3();
Innerinterface1.fun4();
interface3.fun2();
}
}