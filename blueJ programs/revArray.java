import java.util.Scanner;
class revArray
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[7];
        System.out.println("Enter 7 numbers :");
        for(int i = 0;i<7;i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the index :");
        int d = sc.nextInt();
        d=d%arr.length;
        reverse(arr,0,d-1);
        reverse(arr,d,arr.length-1);
        reverse(arr,0,arr.length-1);
        for(int i = 0;i<7;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    public static void reverse(int[] arr2,int i, int j)
    {
        while(i<j)
        {
                int n = arr2[i];
                arr2[i]=arr2[j];
                arr2[j]=n;
                i++;
                j--;
        }
    }
}