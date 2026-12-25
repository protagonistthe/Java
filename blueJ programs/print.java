import java.util.Scanner;
class print
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a no.");
        int a = sc.nextInt();
        for(int i =a;i>0;i--)
        {
        System.out.println(i);
        }
    }
}