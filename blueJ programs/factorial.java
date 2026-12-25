import java.util.Scanner;
class factorial
{
    public static int factorial(int b)
    {
        int fac =1;
        for(int i =1;i<=b;i++)
        {
            fac=fac*i;
        }
        return fac;
    }
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n and r");
        int a = sc.nextInt();
        int c = sc.nextInt();
        
        int comb= factorial(a)/(factorial(c)*factorial(a-c));
        System.out.println("Combination is : "+comb);
    }
}