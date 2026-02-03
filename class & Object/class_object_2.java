class samarth
{
    int a;
    int b;
    static int c;
    static void setdata()
    {
        System.out.println("Data is set");
    }
}
public class class_object_2
{
public static void main(String[] args) 
{
   samarth s1 = new samarth();
   samarth s2 = new samarth();
   
    s1.a = 10;
    s1.b = 20;
    samarth.c = 30;
System.out.println(s1.a);
System.out.println(s1.b);   
System.out.println(samarth.c);
    s2.a = 40;
    s2.b = 50;
    samarth.c = 60;  
System.out.println(s2.a);
System.out.println(s2.b);
System.out.println(samarth.c);
    samarth.setdata();
    
}
}
