package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * Given an integer array arr, return all the unique pairs [arr[i], arr[j]] such that i != j and arr[i] + arr[j] == 0.
 */
public class PairSum {

    public static List<int[]> twoPointer(int[] nums, int target) {
        Arrays.sort(nums);
        List<int[]> arrList = new ArrayList<>();
        int l=0, r=nums.length-1;

        while(l<r){
            int sum = nums[l] + nums[r];
            if(sum == target){
                arrList.add(new int[]{nums[l], nums[r]});
                l++;
            }
            else if(sum > target)
                r--;
            else
                l++;
        }
        return arrList;
    }

    public static List<int[]> hashingApproach(int[] nums, int target) {
        List<int[]> arrList = new ArrayList<>();
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for(int n : nums){
            int remNumber = target-n;
            if(freqMap.containsKey(remNumber)) arrList.add(new int[]{remNumber, n});
            else
                freqMap.put(n,1);
        }
        return arrList;
    }

    public static void main(String[] args) {
        int[] arr = {6, 1, 8, 0, 4, -9, -1, -10, -6, -5};

        // print results
        for (int[] pair : hashingApproach(arr,0)) {
            System.out.println(Arrays.toString(pair));
        }
    }
}
