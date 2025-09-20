package Arrays;

import java.util.Arrays;

/**
 * Given an integer array of N elements. You need to find the maximum sum of two elements such that sum is closest to zero.
 */
public class ClosestToZero {

    public static int twoPointerApproach(int[] nums){
        Arrays.sort(nums);
        int closestSum = Integer.MAX_VALUE;

        int l=0;
        int r=nums.length-1;

        while(l<r){
            int currentSum = nums[l]+nums[r];
            if(Math.abs(currentSum) < Math.abs(closestSum)){
                closestSum = currentSum;
            }
            if(currentSum == 0) return 0;
            else if (currentSum < 0) l++;
            else r--;
        }
        return closestSum;
    }

    public static void main(String[] args) {
        int[] arr = {-21,-67, -37, -18, 4, -65};
        System.out.println(twoPointerApproach(arr));
    }
}
