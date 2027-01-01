class Solution {
    public int maxProduct(int[] nums) {
        long[] arr = new long[nums.length];
        for(int i = 0 ; i < nums.length ; i++){
            long max = Integer.MIN_VALUE;
            long p = 1;
            for(int j = i ; j < nums.length ; j++){
                p *= nums[j];
                max = Math.max(max,p);
            }
            arr[i] = max;
        }
        int soln = Integer.MIN_VALUE;
        for(long i : arr) soln = Math.max(soln,(int)i);
        return soln;
    }
}