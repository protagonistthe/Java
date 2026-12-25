import java.util.*;
class ques
{
    int met(int[] arr)
    {
        int low=0; int high = arr.length-1; int single=0; 
        if(arr[low]!=arr[low+1]) return arr[low];
        if(arr[high]!=arr[high-1]) return arr[high];
        while(high>low)
        {
            int mid = (low+high)/2;
            if(arr[mid]==arr[mid-1]) low=mid+1;
            else if(arr[mid]==arr[mid+1]) high = mid-1;
            else if(arr[mid]!=arr[mid+1]&&arr[mid]!=arr[mid-1]) return arr[mid];
        }
        return -1;
    }
}