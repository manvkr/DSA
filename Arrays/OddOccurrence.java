package Arrays;

/**
 * You are given an array of 'N' elements. In this given array, each element appears an even number of times except one
 * element which appears odd no. of times. Your task is to find the element which occurs an odd number of times.
 *
 * For example :
 * Input array [5,5,6,4,6],If we look at the frequency of different elements in this array.We can see,4 appears an odd
 * number of times, so our answer will be 4
 */
public class OddOccurrence {

    public static int XORApproach(int[] nums) {
        int xorOfNum = 0;

        for(int arr: nums){
            xorOfNum^=arr;
        }

        return xorOfNum;
    }

    public static void main(String[] args) {
        int nums[] = {1,2,3,3,2,1,4};
        System.out.println(XORApproach(nums));
    }
}
