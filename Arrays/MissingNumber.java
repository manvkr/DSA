package Arrays;

/**
 * Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is
 * missing from the array.
 */
public class MissingNumber {

    public static int XORApproach(int[] nums, int n) {
        int xorOfNum = 0;

        for(int i=0; i<=n; i++)
            xorOfNum^= i;

        for(int arr: nums){
            xorOfNum^=arr;
        }

        return xorOfNum;
    }

    public static int sumCalcApproach(int[] nums, int n) {
       int sumOfTotalNums = (n*(n+1))/2;
       int sumOfArr = 0;
       for(int i : nums){
           sumOfArr+= i;
       }
        return sumOfTotalNums-sumOfArr;
    }

    /*
        AP3: Sort the array and compare arr[i] & arr[i+1]
        if(arr[i] != arr[i+1]-1)
            return i+1

        AP4: compare with two for loops
        one for actual array
        another for i to n numbers
     */

    public static void main(String[] args) {
        int nums[] = {9,6,4,2,3,5,7,0,1};
        System.out.println(sumCalcApproach(nums,9));
    }
}
