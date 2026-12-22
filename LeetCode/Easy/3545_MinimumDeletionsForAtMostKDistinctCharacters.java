/**
 * Problem Link : https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int minDeletion(String s, int k) {
        int count=0;
        int x=0;
        List<Integer> list = new ArrayList<>();
        Map<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }
        for(char ch:hm.keySet())
        {
            list.add(hm.get(ch));
        }
        Collections.sort(list);
        if(hm.size()<=k)
        {
            return 0;
        }
        else{
            for(int val:list)
            {
                if(x==hm.size()-k)
                {
                    break;
                }
                count+=val;
                x++;
            }
        }
        return count;
        
    }
}
