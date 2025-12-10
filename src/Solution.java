
import java.util.Deque;
import java.util.LinkedList;

public class Solution {
    public int[] maxSlidingWindow(int nums[], int k) {
        /**
         * checking edge cases
         */
        if (nums == null || nums.length == 0 || k <= 0) {
            // return an empty array
            return new int[0];
        }
        /**
         * initializing variables
         */
        int n = nums.length;
        // Here 'n - k + 1' represents the sliding window
        int[] result = new int[n - k + 1];
        // This keeps track of indices from the input array
        Deque<Integer> deque = new LinkedList<>();

        /**
         * loop through the entire input array
         */
        for (int i = 0; i < n; i++) {
            /**
             * Remove indices that are out of the current window (as in, that are exceeding
             * or that need to be kicked out)
             * Here:
             * deque.peek()--> Very first element in our queue(also the largest element)
             * 
             */
            while (!deque.isEmpty() && deque.peek() < i + k - 1) {
                deque.poll();
            }
            /**
             * Remove indices whose corresponding value are less than nums[i] by iterating
             * over all the values that are smaller tahn the current given value and keep
             * removing them when needed.
             */
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            /**
             * Add the current index to the deque
             */
            deque.offer(i);
            /**
             * Add the maximum element of the current window to the result
             * Here:
             * deque.peek()--> Very first location inside the queue. It is added after i >=
             * k - 1
             */
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peek()];
            }
        }
        return result;
    }
}
