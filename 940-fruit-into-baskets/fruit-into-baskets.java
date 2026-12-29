class Solution {
    public int totalFruit(int[] fruits) {
        int l = 0, max = 0;

        HashMap<Integer, Integer> a = new HashMap<>();

        for (int r = 0; r < fruits.length; r++) {

            a.put(fruits[r],
                a.getOrDefault(fruits[r], 0) + 1);

            while (a.size() > 2) {
                a.put(fruits[l], a.get(fruits[l]) - 1);

                if (a.get(fruits[l]) == 0) {
                    a.remove(fruits[l]);
                }

                l++;
            }

            max = Math.max(max, r - l + 1);
        }

        return max;
    }
}