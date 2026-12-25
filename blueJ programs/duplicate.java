class duplicate
{
    public static void met(int[] arr)
    {
        int sum=0;
        int sumN=0;
        for(int i =0;i<arr.length;i++)
        sumN+=i;
        for(int i=0;i<arr.length;i++)
        sum+=arr[i];
        
        System.out.println("The duplicate number is :"+(sum-sumN));
    }
}