class bubbleSort
{
    public static void met(int[] arr)
    {
        int n = arr.length;
        for(int i=0;i<n-1;i++)
        {
            int swap=0;
            for(int j = 0;j<n-1;j++)
            {
                if(arr[j]<arr[j+1])
                {
                    int p=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=p;
                    swap++;
                }
            }
            if(swap==0) break;
        }
        for(int i= 0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}