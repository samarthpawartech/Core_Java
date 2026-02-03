class Samarth
{
    int a;
    int b;
    private static int c;
    void setdata()
    {
        c=15;
        System.out.println(c);
    }
}
public class Static_Member
{
    public static void main(String[] args)
    {
        Samarth s1 = new Samarth();
        s1.setdata();
    }
}