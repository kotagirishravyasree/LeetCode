/**
 * Problem Link : https://leetcode.com/problems/harshad-number/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum=0;
        int num=x;
        while(x!=0)
        {
            int ld=x%10;
            sum+=ld;
            x=x/10;
        }
        if(num%sum==0)
        {
            return sum;
        }
        return -1;
        
    }
}
