import java.util.Scanner;
class revNum
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no.");
        int num = sc.nextInt();
        int a = num;
        int rev=0;
        while(a!=0)
        {
            rev*=10;
            rev+=(a%10);
            a=a/10;
        }
        System.out.println("reverse of "+num+" is "+rev);
    }
}