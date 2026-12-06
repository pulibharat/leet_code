class Solution {
    public void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i+1]) {
            i--;
        }
        if (i == -1) {
            reverse(nums, 0, nums.length-1);
            return;
        }
        int j = nums.length - 1;
        while (nums[j] <= nums[i]) {
            j--;
        }

        swap(nums, i, j);
        reverse(nums, i+1, nums.length-1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

}



// class Solution {
//     public void nextPermutation(int[] nums) {
//         int n = nums.length;

//         // Step 1: Find breakpoint
//         int i = n - 2;

//         while (i >= 0 && nums[i] >= nums[i + 1]) {
//             i--;
//         }

//         // Step 2: If no breakpoint, reverse entire array
//         if (i == -1) {
//             reverse(nums, 0, n - 1);
//             return;
//         }

//         // Step 3: Find smallest greater element from right
//         int j = n - 1;

//         while (nums[j] <= nums[i]) {
//             j--;
//         }

//         // Step 4: Swap
//         swap(nums, i, j);

//         // Step 5: Reverse suffix
//         reverse(nums, i + 1, n - 1);
//     }

//     private void swap(int[] nums, int index1, int index2) {
//         int temp = nums[index1];
//         nums[index1] = nums[index2];
//         nums[index2] = temp;
//     }

//     private void reverse(int[] nums, int left, int right) {
//         while (left < right) {
//             int temp = nums[left];
//             nums[left] = nums[right];
//             nums[right] = temp;

//             left++;
//             right--;
//         }
//     }
// }
