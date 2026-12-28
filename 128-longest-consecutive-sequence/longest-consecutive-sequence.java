class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        int longest = 0;
        Set<Integer> set = new HashSet<>();
        for(int i = 0 ; i < n ; i++) set.add(nums[i]);
        for(int curr : set){
            if(!set.contains(curr - 1)){
                int num = curr;
                int length = 1;
                while(set.contains(num + 1)){
                    num = num + 1;
                    length++;
                }
                longest = Math.max(longest,length);
            }
        }
        return longest;
    }
}