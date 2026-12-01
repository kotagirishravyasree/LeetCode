/**
 * Problem Link : https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList <Boolean> result= new ArrayList<> ();
        int max=candies[0];
        for(int i=0;i<candies.length;i++)
        {
            if(candies[i]>max)
            {
                max=candies[i];
            }
        }
        for(int i=0;i<candies.length;i++)
        {
            if(candies[i]+extraCandies<max)
            {
                result.add(false);
            }
            else
            {
                result.add(true);
            }
        }
        return result;
        
    }
}
