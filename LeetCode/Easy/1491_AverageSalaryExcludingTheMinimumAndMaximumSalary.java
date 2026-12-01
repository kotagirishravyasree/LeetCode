/**
 * Problem Link : https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public double average(int[] salary) {
        int len=salary.length;
        double sum=0;
        Arrays.sort(salary);
        for(int i=1;i<salary.length-1;i++)
        {
            sum+=salary[i];
        }
        return sum/(len-2);


        
    }
}
