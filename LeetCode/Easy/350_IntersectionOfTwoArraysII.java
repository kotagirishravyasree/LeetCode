/**
 * Problem Link : https://leetcode.com/problems/intersection-of-two-arrays-ii/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        ArrayList<Integer> lst=new ArrayList<>();
        HashMap<Integer,Integer> hm1=new HashMap<>();
        HashMap<Integer,Integer> hm2=new HashMap<>();
        for(int i=0;i<nums1.length;i++)
        {
            hm1.put(nums1[i],hm1.getOrDefault(nums1[i],0)+1);
        }
        for(int i=0;i<nums2.length;i++)
        {
            hm2.put(nums2[i],hm2.getOrDefault(nums2[i],0)+1);
        }
        if(hm1.size()<hm2.size())
        {
            for(int ele:hm1.keySet())
            {
                if(hm2.containsKey(ele))
                {
                    int num=Math.min(hm1.get(ele),hm2.get(ele));
                    while(num!=0)
                    {
                        lst.add(ele);
                        num--;
                    }
                }
            }
        }
        else
        {
            for(int ele:hm2.keySet())
            {
                if(hm1.containsKey(ele))
                {
                    int num=Math.min(hm1.get(ele),hm2.get(ele));
                    while(num!=0)
                    {
                        lst.add(ele);
                        num--;
                    }
                }
            }
        }
        int[] arr = lst.stream().mapToInt(Integer::intValue).toArray();
        return arr;
    }
}
