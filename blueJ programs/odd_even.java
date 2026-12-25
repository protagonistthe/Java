import java.util.Scanner;
class odd_even{
    public static void main() {
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter a positive integer :");
     int a = sc.nextInt();
     if (a<1) System.out.println("you have not entered a positive no.");
     else if (a%2==0) System.out.println("Even number.");
     else System.out.println("Odd number.");
     
      System.out.println((a%2==0)?"Even":"Odd");
    }
}