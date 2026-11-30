/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/print-first-n-fibonacci-numbers1002/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    ArrayList<Integer> list=new ArrayList<>();
    int f1=0,f2=1;
    public ArrayList<Integer> fibonacciNumbers(int n) {
        if(n==1)
        {
            list.add(f1);
            return list;
        }
        if(n==2)
        {
            list.add(f1);
            list.add(f2);
            return list;
        }
        else{
            list.add(f1);
            list.add(f2);
            for(int i=3;i<=n;i++)
            {
              int f3=f1+f2;
              list.add(f3);
              f1=f2;
              f2=f3;
            }
        }
        
        return list;
    }
}
