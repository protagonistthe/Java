import java.util.Scanner;
class math
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        System.out.println(Math.max(c,Math.max(a,b)));
        System.out.println(Math.pow(0,0));
    }
}