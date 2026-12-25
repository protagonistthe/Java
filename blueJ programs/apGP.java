import java.util.Scanner;
class apGP
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int a = sc.nextInt();
        //ap
        int n= -2;
        int d = 5;
        System.out.println("AP is :");
        for (int i = 0;i<a;i++)
        {   
            System.out.print(n +" ");
            n=n+d;
        }
        System.out.println();
        //gp
        n=-2;
        System.out.println("GP is :");
                for (int i = 0;i<a;i++)
        {
            
            System.out.print(n+" ");
            n=n*d;
        }
    }
}