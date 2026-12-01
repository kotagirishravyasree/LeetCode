/**
 * Problem Link : https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int[] finalPrices(int[] prices) {
        int[] ans=new int[prices.length];
        ans[prices.length-1]=prices[prices.length-1];
        int index=0;
        for(int i=0;i<prices.length-1;i++)
        {
            boolean change=false;
            for(int j=i+1;j<prices.length;j++)
            {
                if(prices[j]<=prices[i])
                {
                    ans[index]=prices[i]-prices[j];
                    change=true;
                    break;
                }
            }
            if(change==false)
            {
                ans[index]=prices[i];
            }
            index++;
        }
        return ans;
        
    }
}
