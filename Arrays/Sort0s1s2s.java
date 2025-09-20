package Arrays;

/**
 * Given an array arr[] containing only 0s, 1s, and 2s. Sort the array in ascending order.
 */
public class Sort0s1s2s {

    public static void swap(int arr[], int a, int b){
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
    }

    public static int[] threePointerApproach(int[] nums){
        int l = 0, m = 0;
        int r = nums.length-1;

        /**
         * Before low: all 0’s
         * Between low and mid: all 1’s
         * After right: all 2’s
         * Between mid and right: unknown elements yet to classify
         */
        while(m<=r){
            int middle = nums[m];
            if(middle == 0){
                swap(nums,l,m);
                m++;
                l++;
            } else if (middle == 1) {
                m++;
            } else if (middle == 2) {
                swap(nums,m,r);
                r--;
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 0, 1};
        int[] result = threePointerApproach(arr);
        for(int r: result){
            System.out.print(r + " ");
        }
    }
}
