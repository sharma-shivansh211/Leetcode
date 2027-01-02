class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int i = asteroids.length - 1; i >= 0; i--) {
            int current = asteroids[i];
            boolean alive = true;
            while (alive
                    && current > 0
                    && !stack.isEmpty()
                    && stack.peek() < 0) {
                int other = stack.peek();
                if (current > -other) stack.pop();
                else if (current == -other) {
                    stack.pop();
                    alive = false;
                }else  alive = false;
            }
            if (alive) stack.push(current);
        }
        int[] result = new int[stack.size()];
        int index = 0;
        for (int asteroid : stack) {
            result[index++] = asteroid;
        }
        for (int left = 0, right = result.length - 1; left < right; left++, right--) {
            int temp = result[left];
            result[left] = result[right];
            result[right] = temp;
        }
        return result;
    }
}