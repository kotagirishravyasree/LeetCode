/**
 * Problem Link : https://leetcode.com/problems/toggle-light-bulbs/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        Set<Integer> st=new HashSet<>();
        for(int i=0;i<bulbs.size();i++)
        {
            int num=bulbs.get(i);
            if(!st.contains(num))
            {
                st.add(num);
                list.add(num);
            }
            else{
                list.remove(Integer.valueOf(num));
                st.remove(num);
            }
        }
        Collections.sort(list);
        return list;
        
    }
}
