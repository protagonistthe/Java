import java.util.Scanner;
class triangle
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a+b>c) System.out.println("they can be the sides of a triangle");
        else System.out.println("They cannot be the sides of a triangle");
    }
}