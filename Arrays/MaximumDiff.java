package Arrays;

/**
 * Given a 0-indexed integer array nums of size n, find the maximum difference between nums[i] and nums[j]
 * (i.e., nums[j] - nums[i]), such that 0 <= i < j < n and nums[i] < nums[j].
 *
 * Return the maximum difference. If no such i and j exists, return -1.
 */
public class MaximumDiff {

    public static int maximumDifference(int[] nums) {

        int minValue = nums[0];
        int diff = -1;   // start with -1, so if no valid pair found we return -1

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > minValue) {
                diff = Math.max(diff, nums[i] - minValue);
            } else {
                minValue = nums[i]; // update minValue if smaller
            }
        }
        return diff;
    }

    public static void main(String[] args) {
        //int[] arr = {9, 4, 3, 2};
        int[] arr = {1, 5, 2, 10};
        System.out.println(maximumDifference(arr));
    }
}
