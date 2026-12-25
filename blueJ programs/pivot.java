class pivot
{ 
    void met(int[] arr,int tar)
    {
        int Larpivot=0; int index=-1;
        int low=0; int high = arr.length;
         outer:while(low<high)
        {
            int mid= low+(high-low)/2;
            if(arr[mid]>arr[mid-1]&&arr[mid]>arr[mid+1])
            {
                Larpivot=mid;
                break outer;
            }
            else if(arr[mid]>arr[mid-1]&&arr[mid]<arr[mid+1]) low=mid+1;
            else high=mid-1;
        }
        low=0; high=Larpivot;
        outer:while(low<high)
        {
            int mid= low+(high-low)/2;
            if(arr[mid]==tar)
            {
                index=mid;
                break outer;
            }
            else if(arr[mid]<tar) low=mid+1;
            else high=mid-1;
        }
        if(index==-1)
        {
            low=Larpivot+1; high=arr.length-1;
            outer:while(low<=high)
            {
                int mid= low+(high-low)/2;
                if(arr[mid]==tar)
                {
                    index=mid;
                    break outer;
                }
                else if(arr[mid]<tar) low=mid+1;
                else high=mid-1;
            }
        }
        if(index==-1) System.out.println("Not found");
        else System.out.println("Found at "+index);
    }
}