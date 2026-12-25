class array
{
    public static void main(int[] arr)
    {   
        int j=1;
        for(int i=0;i<arr.length;)
        {
            int n = arr[i];
            arr[i] = arr[j];
            arr[j] = n;
            i+=2;
            j+=2;
        }
        for(int i = 0;i<arr.length;i++)
        {
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }  
}