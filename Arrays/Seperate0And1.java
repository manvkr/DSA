package Arrays;

/**
 * Given an array arr consisting of only 0's and 1's in random order. Modify the array in-place to segregate 0s onto the
 * left side and 1s onto the right side of the array.
 */
public class Seperate0And1 {

    public static int[] twoPointer(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l<r) {
           while (l<r && nums[l] == 0) l++;
           while (l<r && nums[r] == 1) r--;

           if(l<r){
               nums[l] = 0;
               nums[r] = 1;
               l++;
               r--;
           }
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] arr = {0, 0, 1, 1, 0};
        int [] result = twoPointer(arr);
        for(int r: result){
            System.out.print(r +" ");
        }
    }
}
