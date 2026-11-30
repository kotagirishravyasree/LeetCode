/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/find-minimum-and-maximum-element-in-an-array4428/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        ArrayList<Integer> list=new ArrayList<>();
        // int max=Integer.MIN_VALUE;
        // int min=Integer.MAX_VALUE;
        // for(int i=0;i<arr.length;i++)
        // {
        //     if(arr[i]>max)
        //     {
        //         max=arr[i];
        //     }
        //     else if(arr[i]<min)
        //     {
        //         min=arr[i];
        //     }
        // }
        Arrays.sort(arr);
        list.add(arr[0]);
        list.add(arr[arr.length-1]);
        return list;
        
    }
}

