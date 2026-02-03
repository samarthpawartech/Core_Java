class addition
{
    public int add(int a, int b)
    {
        return a + b;
    }
    public int add(int a, int b, int c)
    {
        return a + b + c;
    }
}
class function_overloading
{
    public static void main(String[] args)
    {
        addition a1 = new addition();
        System.out.println("Sum of 2 numbers: " + a1.add(10, 20));
        System.out.println("Sum of 3 numbers: " + a1.add(10, 20, 30));
    }
}