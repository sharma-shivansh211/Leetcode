class Solution {
    public int trap(int[] nums) {
        int n = nums.length;
        int lmax = 0, rmax = 0;
        int[] prefix = new int[n];
        int[] sufix = new int[n];
        for(int i = 0,j=n-1 ; i < n ; i++,j--){
            prefix[i] = lmax;
            sufix[j] = rmax;
            if(nums[i] > lmax) lmax = nums[i];
            if(nums[j] > rmax) rmax = nums[j];
        }
        int water = 0;
        for(int i = 0 ; i < n ; i++) water += Math.max(0, Math.min(sufix[i], prefix[i]) - nums[i]);
        return water;
    }
}