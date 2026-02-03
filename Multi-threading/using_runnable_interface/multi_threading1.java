class process1 implements Runnable
{
    public void run() 
    {
        int i;
        for(i = 1; i < 10; i++)
        {
            System.out.println("Process 1: " + i);
        }
    }
}
class process2 implements Runnable
{
    public void run()
    {
        int i;
        for(i = 1; i < 10; i++)
        {
            System.out.println("Process 2: " + i);
        }
    }
}
public class multi_threading1
{
    public static void main(String[] args)
    {
        process1 p1 = new process1();
        process2 p2 = new process2();
        
        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2); 
        
        t1.start();
        t2.start();
        
        
    } 
}    