class samsung
{
    void setCamera()
    {
        System.out.println("Samsung Camera");
    }
}
class samsungS20 extends samsung
{
    
    void setCamera()
    {
        System.out.println("Samsung S20 Camera");
    }
}
public class function_overriding
{
    public static void main(String[] args)
    {
        samsung s = new samsungS20();
        s.setCamera();
    }
}