/**
 * Problem Link : https://leetcode.com/problems/baseball-game/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<operations.length;i++)
        {
            String s=operations[i];
            if(s.equals("C"))
            {
                if(!st.isEmpty())
                {
                   st.pop();
                }
            }
            else if(s.equals("D"))
            {
                int n=st.pop();
                // int n=st.peek();
                int twice=2*n;
                st.push(n);
                st.push(twice);

            }
            else if(s.equals("+"))
            {
                int n1=st.pop();
                int n2=st.pop();
                int sum=n1+n2;
                st.push(n2);
                st.push(n1);
                st.push(sum);
            }
            else{
                st.push(Integer.parseInt(s));
            }
        }
        int sum=0;
        for(int ele:st)
        {
            sum+=ele;
        }
        return sum;
        
    }
}
