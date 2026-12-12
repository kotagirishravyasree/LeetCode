/**
 * Problem Link : https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public long maxProduct(int[] nums) {
        ArrayList<Integer> list=new ArrayList<>();
        for (int num : nums) {
           list.add(num);
        }

        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        long ans=0;
        for(int i=0;i<list.size();i++)
        {
            int num=list.get(i);
            if(num<0)
            {
                num=-1*list.get(i);
            }
            if(max1<num)
            {
                 max2 = max1;
                 max1 = num;
            }
            else if(max2<num)
            {
                max2=num;
            }
        }
        if(max1==0 || max2==0)
        {
            return 0;
        }
        if(list.indexOf(max1)==-1)
        {
            max1=max1*-1;
        }
        if(list.indexOf(max2)==-1)
        {
            max2=max2*-1;
        }
        if(max1<0 && max2<0 || max1>0 && max2>0)
        {
               ans=(long)max1*max2*100000L;
        }
        else{
            ans=(long)max1*max2*-1*100000L;
        }
        return ans;
        
    }
}
