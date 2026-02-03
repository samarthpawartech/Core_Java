class Process extends Thread
{
int i;
    public void run()
    {
        for(i=1;i<=10;i++)
        {
            System.out.println("Thread 1: " + i);
        }
    }
}

class Process2 extends Thread
{
    public void run()
    {
        int i;
        for(i=1;i<=10;i++)
        {
            System.out.println("Thread 2: " + i);
        }
    }
}
public class thread1
{
    public static void main(String[] args)
    {
        Process p1 = new Process();
        Process2 p2 = new Process2();

       p1.start();
       p2.start();
    }
}