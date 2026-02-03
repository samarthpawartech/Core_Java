class Samarth
{
    {
    System.out.println("Initialization block of Samarth class");
    }
    {
    System.out.println("Second initialization block of Samarth class");
    }
    {
    System.out.println("Third initialization block of Samarth class");
    }
Samarth()
{
    System.out.println("Constructor of Samarth class");
}
}
public class initialization_block 
{
public static void main(String[] args)
{
    System.out.println("Main method started");
    Samarth s = new Samarth();
    System.out.println("Main method ended");    
}
}