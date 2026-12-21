/**
 * Problem Link : https://leetcode.com/problems/can-place-flowers/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count=0;
        for(int i=0;i<flowerbed.length;i++)
        {
            if(flowerbed[i]==0)
            {
                if(i-1>=0 && i+1<flowerbed.length)
                {
                    if(flowerbed[i-1]!=1 && flowerbed[i+1]!=1)
                    {
                        count++;
                        flowerbed[i]=1;
                    }
                }
                else if(i-1<0 && (i + 1 == flowerbed.length || flowerbed[i+1]!=1))
                {
                    count++;
                    flowerbed[i]=1;
                }
                else if(i+1==flowerbed.length && (i - 1 < 0 ||flowerbed[i-1]!=1))
                {
                    count++;
                    flowerbed[i]=1;
                }
            }
        }
        if(count>=n)
        {
            return true;
        }
        return false;
        
    }
}
