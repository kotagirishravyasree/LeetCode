class Solution {
    public int[] numberGame(int[] nums) {
        // PriorityQueue<Integer> pq=new PriorityQueue<>();
        int[] ans=new int[nums.length];
        // for(int i=0;i<nums.length;i++)
        // {
        //     pq.add(nums[i]);
        // }
        // while(!pq.isEmpty())
        // {
        //     int temp1=pq.poll();
        //     int temp2=pq.poll();
        //     ans[index++]=temp2;
        //     ans[index++]=temp1;

        // }
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i=i+2)
        {
            ans[i]=nums[i+1];
            ans[i+1]=nums[i];
        }
        return ans;

    }
}