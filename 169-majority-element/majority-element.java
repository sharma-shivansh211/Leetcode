class Solution {
    public int majorityElement(int[] nums) {
        int ct = 1;
        int element = nums[0];
        Arrays.sort(nums);
        int prev = nums[0];
        for(int i = 1 ; i < nums.length ; i++){
            if (prev == nums[i]){
                ct++;
            }else{
                prev = nums[i];
                ct = 1;
            }
            if(ct > nums.length/2) element = nums[i];
        }
        return element;
    }
}