import java.util.Scanner;
class sumDigits
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no.");
        int num = sc.nextInt();
        int a = num;
        int sum =0;
        while(a!=0)
        {
            sum= sum +(a%10);
            a/=10;
        }
        System.out.println("sum of the digits in "+num+" is "+sum);
    }
}