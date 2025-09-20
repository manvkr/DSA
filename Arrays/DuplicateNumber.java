package Arrays;

import java.util.HashMap;

/**
 * Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
 *
 * There is only one repeated number in nums, return this repeated number.
 */
public class DuplicateNumber {

    public static int XORApproach(int[] nums, int n) {
        int xorNum = 0;
        for(int i=0; i<=n; i++){
            xorNum^= i;
        }

        for(int k:nums){
            xorNum^= k;
        }

        return xorNum;
    }

    public static int hashingApproach(int[] nums) {
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for(int n: nums){
            if(freqMap.containsKey(n)) return n;
            freqMap.put(n,1);
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {1,3,4,2,2};
        //int arr[] = {3,3,3,3,3};
        System.out.println(XORApproach(arr,4));
        System.out.println(hashingApproach(arr));
    }
}
