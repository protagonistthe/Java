class addArray
{
    public static void add(int[] a , int[] b)
    {
        int i =0;
        int j=0;
        int k=0;
        int n = a.length+b.length;
        int[] c = new int[n];
        while(i<a.length&&j<b.length)
        {
            if(a[i]>b[j])
            {
                c[k] = b[j];
                j++;
            }
            else if(a[i]<b[j])
            {
                c[k] =a[i];
                i++;
            }
            else
            {
                c[k] = a[i];
                i++; j++;
            }
            k++;
        }
        while(i < a.length)
{
    c[k] = a[i];
    i++;
    k++;
}

while(j < b.length)
{
    c[k] = b[j];
    j++;
    k++;
}
        for(int r =0;r<n;r++)
        {
            System.out.print(c[r]+" ");
        }
    }
}