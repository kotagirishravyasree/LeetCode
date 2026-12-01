/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/remove-common-characters-and-concatenate-1587115621/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public static String concatenatedString(String s1, String s2) {
        // code here
        StringBuilder sb=new StringBuilder();
        Set<Character> set=new HashSet<>();
        for(int i=0;i<s1.length();i++)
        {
            char ch=s1.charAt(i);
            if(s2.contains(ch+"")){
            set.add(s1.charAt(i));
            }
        }
        for(int i=0;i<s1.length();i++)
        {
            char ch=s1.charAt(i);
            if(!set.contains(ch))
            {
                sb.append(ch);
            }
        }
        for(int i=0;i<s2.length();i++)
        {
            char ch=s2.charAt(i);
            if(!set.contains(ch))
            {
                sb.append(ch);
            }
        }
        if(sb.length()==0)
        {
            return "-1";
        }
        return sb.toString();
        
    }
}

