import java.util.Scanner;
class digit
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no.");
        int num = sc.nextInt();
        int a = num;
        int count;
        for (count = 0; a!=0;count++)
        {
            a/=10;
        }
        System.out.println(num+" is a "+count+" digit number.");
    }
}