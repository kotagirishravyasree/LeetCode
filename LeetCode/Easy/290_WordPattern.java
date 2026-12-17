/**
 * Problem Link : https://leetcode.com/problems/word-pattern/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean wordPattern(String pattern, String s) {
        Map<Character,String> hm=new HashMap<>();
        Map<String,Character> hm1=new HashMap<>();
        String[] arr=s.split(" ");
        if(pattern.length()!=arr.length)
        {
            return false;
        }
        for(int i=0;i<arr.length;i++)
        {
           char ch=pattern.charAt(i);
           if(hm.containsKey(ch) && !hm.get(ch).equals(arr[i]))
           {
              return false;
           }
           hm.put(ch,arr[i]);
        }
        for(int i=0;i<arr.length;i++)
        {
           char ch=pattern.charAt(i);
           if(hm1.containsKey(arr[i]) && !hm1.get(arr[i]).equals(ch))
           {
              return false;
           }
           hm1.put(arr[i],ch);
        }
        return true;
        
    }
}
