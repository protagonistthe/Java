import java.util.Scanner;
class print1
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        for (int i =0; i<=n ;i++)
        {
         
            System.out.println(i);
            System.out.println(n-i);
            
        }
    }
}