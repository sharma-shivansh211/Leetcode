class Solution {
    public int majorityElement(int[] nums) {
        int cd = 0;
        int vote = 0;
        for(int i = 0 ; i < nums.length ; i++){
            if(vote == 0){
                cd = nums[i];
                vote = 1;
            }else if(nums[i] == cd) vote++;
            else vote--;
        }
        return cd;
    }
}