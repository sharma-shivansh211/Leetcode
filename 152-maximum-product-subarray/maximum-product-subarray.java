class Solution {
    public int maxProduct(int[] nums) {
        int[] arr = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++){
            int max = Integer.MIN_VALUE;
            int p = 1;
            for(int j = i ; j < nums.length ; j++){
                p *= nums[j];
                max = Math.max(max,p);
            }
            arr[i] = max;
        }
        int soln = Integer.MIN_VALUE;
        for(int i : arr) soln = Math.max(soln,i);
        return soln;
    }
}