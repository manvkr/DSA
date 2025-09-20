package Arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * Given an integer array of size n, find all elements that appear more than ⌊ n/3 ⌋ times.
 */
public class MajorityElement3 {

    public static List<Integer> majorityElement(int[] nums) {
        int votes_cnd1 = 0;
        int votes_cnd2 = 0;
        int candidate1 = 0;
        int candidate2 = 0;
        List<Integer> arrList = new ArrayList<>();

        for(int n: nums){
            if(votes_cnd1 == 0){
                candidate1 = n;
                votes_cnd1 = 1;
            }
            else if(votes_cnd2 == 0){
                candidate2 = n;
                votes_cnd2 = 1;
            }
            else if(candidate1 == n){
                votes_cnd1++;
            }
            else if (candidate2 == n) {
                votes_cnd2++;
            } else {
                votes_cnd1--;
                votes_cnd2--;
            }
        }

        int majorityEle1 = 0;
        int majorityEle2 = 0;

        for(int i : nums){
            if(i==candidate1) majorityEle1++;
            else if (i==candidate2) majorityEle2++;
        }

        if(majorityEle1>nums.length/3) arrList.add(candidate1);
        if(majorityEle2>nums.length/3) arrList.add(candidate2);
        return arrList;
    }

    public static void main(String[] args) {
        int[] arr = {1,2};
        List<Integer> result = majorityElement(arr);
        for(int i: result) {
            System.out.print(i + " ");
        }
    }
}
