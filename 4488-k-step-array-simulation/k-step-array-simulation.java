
class Solution {
    public int[] simulateArray(int[] nums, int k) {
        
        for(int i=0; i<k; i++) {
            
            int[] updated = nums.clone();

            for(int j=0; j<nums.length; j++) {
                
                if(j>0 && nums[j]>nums[j-1]) {
                    updated[j]++;
                }

                if(j<nums.length-1 && nums[j]<=nums[j+1]) {
                    updated[j]--;
                }
            }

            nums = updated;
        }

        return nums;
    }
}
