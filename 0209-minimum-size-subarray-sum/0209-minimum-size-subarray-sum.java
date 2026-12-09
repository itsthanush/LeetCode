class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int n=nums.length;
        int windowSum=0;
        int ans=n + 1;
        int left=0;

        for(int right=0;right<nums.length;right++){
            windowSum+=nums[right];

            while(windowSum >= target){
                ans=Math.min(ans,right - left + 1);
                windowSum-=nums[left];
                left++;
            }

        }

        return ans == n + 1 ? 0 : ans;

    }
}