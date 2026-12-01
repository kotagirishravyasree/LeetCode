/**
 * Problem Link : https://leetcode.com/problems/count-integers-with-even-digit-sum/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int countEven(int num) {
        int count=0;
        for(int i=1;i<=num;i++)
        {
            int n=i;
            int sum=0;
            while(n!=0)
            {
                int ld=n%10;
                sum+=ld;
                n=n/10;
            }
            if(sum%2==0)
            {
                count++;
            }
        }
        return count;
        
    }
}
