
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        for (int i = 0; i < n; i++) {
            if (lights[i] == 0) continue;
            int st = Math.max(0, i - lights[i]);
            int end = Math.min(n - 1, i + lights[i]);
            diff[st]++;
            if(end + 1 < n) diff[end + 1]--;
        }
        int sum = 0;
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            sum += diff[i];
            arr[i] = sum;
        }
        int bulb = 0;
        int i = 0;
        while (i < n) {
            if (arr[i] > 0) {
                i++;
            } else {
                bulb++;
                i += 3;
            }
        }
        return bulb;
    }
}
