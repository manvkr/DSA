package Arrays;

/**
 * Given an array of integers nums which is sorted in ascending order, and an integer target, write a function to search
 * target in nums. If target exists, then return its index. Otherwise, return -1.
 */
public class BinarySearch {

    static int search(int[] nums, int target) {
        int l=0; int r=nums.length-1;

        if(target < nums[l] || target > nums[r]) return -1;

        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid] == target)
                return mid;
            else if (target > nums[mid]) {
                l = mid+1;
            }else{
                r = mid-1;
            }
        }
        return -1;
    }

    static int searchRecursion(int[] nums, int l, int r, int target) {
        if(l>r) return -1;

        int mid = l+(r-l)/2;
        if(nums[mid] == target)
            return mid;

        if(target > nums[mid]){
            return searchRecursion(nums, mid+1, r, target);
        }

        return searchRecursion(nums, l, mid-1, target);

    }

    public static void main(String[] args) {
        int[] nums = {-1,0,3,5,9,12};
        int i = searchRecursion(nums,0,nums.length-1, 9);
        //int i = search(nums,2);
        System.out.println(i);

    }
}
