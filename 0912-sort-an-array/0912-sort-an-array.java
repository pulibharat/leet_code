


class Solution {
  int[] temp;
    public int[] sortArray(int[] nums) {
        temp=new int[nums.length];
        mergesort(nums, 0, nums.length - 1);
        return nums;
    }

    private void mergesort(int[] nums, int low, int high) {
        if (low >= high) return;

        int mid = low + (high - low) / 2;

        mergesort(nums, low, mid);
        mergesort(nums, mid + 1, high);
        merge(nums, low, mid, high);
    }

    private void merge(int[] nums, int low, int mid, int high) {
        // List<Integer> temp = new ArrayList<>();

        int left = low;
        int right = mid + 1;
        int k=low;
        while (left <= mid && right <= high) {
            if (nums[left] <= nums[right]) {
            temp[k] = nums[left];
            left++;
            } else {
                temp[k]=nums[right];
                right++;
            }
            k++;
        }

        while (left <= mid) {
             temp[k]=nums[left];
            left++;
            k++;
        }

        while (right <= high) {
            temp[k]=nums[right];
            right++;
            k++;
        }

        for (int i = low; i <= high; i++) {
            nums[i] = temp[i];
        }
    }
}


// class Solution {
//     public int[] sortArray(int[] nums) {

//         quicksort(nums, 0, nums.length - 1);
//         return nums;
//     }

//     public static void quicksort(int[] nums, int low, int high) {

//         if (low < high) {
//             int pindex = partition(nums, low, high);

//             quicksort(nums, low, pindex);
//             quicksort(nums, pindex + 1, high);
//         }
//     }

//     public static int partition(int[] nums, int low, int high) {

//         int i = low;
//         int j = high;
//         int pivot = nums[low];

//         while (i < j) {

//             while (i <= high && nums[i] <= pivot) {
//                 i++;
//             }

//             while (j >= low && nums[j] > pivot) {
//                 j--;
//             }

//             if (i < j) {
//                 int temp = nums[i];
//                 nums[i] = nums[j];
//                 nums[j] = temp;
//             }
//         }

//         int temp = nums[low];
//         nums[low] = nums[j];
//         nums[j] = temp;

//         return j;
//     }
// }