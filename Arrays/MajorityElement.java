package Arrays;

/**
 * Given an array nums of size n, return the majority element.
 *
 * The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element
 * always exists in the array.
 */
public class MajorityElement {

    public static int majorityElement(int[] nums) {
        int votes = 0;
        int candidate = 0;

        for(int i : nums){
            if(votes == 0) {
                candidate = i;
                votes = 1;
            }
            if(i==candidate) {
                votes++;
            }else votes--;
        }

        int elementCount = 0;
        for(int n: nums){
            if(candidate == n) elementCount++;
        }

        if(elementCount>nums.length/2) return candidate;
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {2,2,1,1,1,2,2};
        System.out.println(majorityElement(arr));
    }
}
