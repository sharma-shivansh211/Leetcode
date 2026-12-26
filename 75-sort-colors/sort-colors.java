class Solution {
    public void sortColors(int[] nums) {
        int r = 0;
        int w = 0;
        int b = 0;
        for(int i = 0 ; i < nums.length ; i++){
            switch(nums[i]){
                case 0:
                    r++;
                    break;
                case 1:
                    w++;
                    break;
                case 2:
                    b++;
                    break;
            }
        }
        int idx = 0;
        for(int i = 0 ; i < r ; i++)
            nums[idx++] = 0;
        for(int i = 0 ; i < w ; i++)
            nums[idx++] = 1;
        for(int i = 0 ; i < b ; i++)
            nums[idx++] = 2;
    }
}