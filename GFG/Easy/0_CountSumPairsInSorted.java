/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/pair-with-given-sum-in-a-sorted-array4940/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    int countPairs(int arr[], int target) {
        int n=arr.length;
        int count=0;
        int left=0,right=n-1;
        while(left<right)
        {
            int sum=arr[left]+arr[right];
            if(sum==target && arr[left]==arr[right])
            {
                int remaining = right - left + 1;
                count += remaining * (remaining - 1) / 2;
                return count;
            }
            else if(sum==target && arr[left]!=arr[right])
            {
                int leftValue=arr[left];
                int rightValue=arr[right];
                int leftCount=0,rightCount=0;
                while(left<=right && arr[left]==leftValue)
                {
                    leftCount++;
                    left++;
                }
                while(right>=left && arr[right]==rightValue)
                {
                    rightCount++;
                    right--;
                }
                count+=leftCount*rightCount;
            }
            else if(sum>target)
            {
                right--;
            }
            else
            {
                left++;
            }
        }
        return count;
        
    }
}

