class oneplus
{
    int x;
    int y;
    int z;
    void setmic()
    {
        System.out.println("mic set successfully");
    }
}
public class class_object_1
{
    public static void main(String[] args) 
    {
    oneplus o1 = new oneplus();
    o1.x = 45;
    o1.y = 45;
    o1.z = 45;  
    System.out.println(o1.x);
    System.out.println(o1.y);
    System.out.println(o1.z);

    o1.setmic();
    System.out.println("Object created successfully"); 
    }
}