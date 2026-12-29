class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int a = 0, b = 0, i;
        int[] soln = new int[m + n];
        for (i = 0; a < m && b < n; i++) {
            if (nums1[a] <= nums2[b]) {
                soln[i] = nums1[a++];
                continue;
            }
            soln[i] = nums2[b++];
        }
        while (a < m)soln[i++] = nums1[a++];

        while (b < n) soln[i++] = nums2[b++];

        for (i = 0; i < m + n; i++) nums1[i] = soln[i];
    }
}
