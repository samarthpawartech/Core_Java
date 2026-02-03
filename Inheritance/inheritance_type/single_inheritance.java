class bank
{
    void bankaccount()
    {
        System.out.println("This is An bank account");
    }
}
class saving extends bank
{
    void savingaccount()
    {
        System.out.println("this Savings Account");
    }
}
public class single_inheritance
{
    public static void main(String[] args) {
        saving s = new saving();
        s.bankaccount();
        s.savingaccount();
    }
}