/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/ceil-the-floor2802/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int[] getFloorAndCeil(int x, int[] arr) {
        int[] ans=new int[2];
        Arrays.sort(arr);
        int low1=0,high1=arr.length-1;
        int low2=0,high2=arr.length-1;
        int ans1=-1,ans2=-1;
        while(low1<=high1)
        {
            int mid=(low1+high1)/2;
            if(arr[mid]<=x)
            {
                ans1=arr[mid];
                low1=mid+1;
            }
            else{
                high1=mid-1;
            }
        }
        while(low2<=high2)
        {
            int mid=(low2+high2)/2;
            if(arr[mid]>=x)
            {
                ans2=arr[mid];
                high2=mid-1;
            }
            else{
                 low2=mid+1;
            }
        }
        ans[0]=ans1;
        ans[1]=ans2;
        return ans;
    }
}

