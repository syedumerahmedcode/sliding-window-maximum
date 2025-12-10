import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        /**
         * You are given an array of numbers 'nums', there is a sliding window of size
         * 'k' which is moving from the very left to the very right. You can only see
         * the 'k' numbers in the window.Each time the sliding window moves right by one
         * position.
         * 
         * Return the max. sliding window.
         */
        System.out.println("Hello, World!");
        int[] input = { 1, 3, -1, -3, 5, 3, 6, 7 };
        int k = 3;
        Solution solution = new Solution();
        int[] output = solution.maxSlidingWindow(input, k);
        System.out.println("The given array of nums is: " + Arrays.toString(input)
                + " and the amximum sliding window possible is: " + Arrays.toString(output));
        System.out.println();

        int[] anotherInput = { 3, 3, 5, 5, 6, 7 };
        k = 3;
        output = solution.maxSlidingWindow(anotherInput, k);
        System.out.println("The given array of nums is: " + Arrays.toString(
                anotherInput)
                + " and the amximum sliding window possible is: " + Arrays.toString(output));
        System.out.println();
    }
}
