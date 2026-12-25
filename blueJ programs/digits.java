import java.util.Scanner;
class digits
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no.");
        int num = sc.nextInt();
        int a = num;
        int count = 0;
        while(a!=0)
        {
            a/=10;
            count++;
        }
        System.out.println(num+" is a "+count+" digit number.");
    }
}