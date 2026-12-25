import java.util.Scanner;
class string
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int num=0;
        for(int i =0; i<s.length();i++)
        {
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u') num++;
        }
        System.out.println("total vowels are : "+num);
    }
}