import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] a) {
        Stack<Integer> stack = new Stack<>();

        boolean shouldPush = true;

        for (int i = 0; i < a.length; i++) {
            shouldPush = true;

            while (shouldPush && !stack.isEmpty() &&
                   a[i] < 0 && stack.peek() > 0) {

                int peek = stack.peek();

                if (peek < a[i] * -1) {
                    stack.pop();
                }
                else if (peek == a[i] * -1) {
                    stack.pop();
                    shouldPush = false;
                }
                else {
                    shouldPush = false;
                }
            }

            if (shouldPush) {
                stack.push(a[i]);
            }
        }

        int[] ans = new int[stack.size()];

        for (int i = 0; i < stack.size(); i++) {
            ans[i] = stack.get(i);
        }

        return ans;
    }
}