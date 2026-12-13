

class Solution {

    public int reversePairs(int[] arr) {
        int n = arr.length;
        return mergeSort(arr, 0, n - 1);
    }

    public int mergeSort(int[] arr, int l, int r) {
        int[] temp = new int[arr.length];
        return mergesorting(arr, l, r, temp);
    }

    public int mergesorting(int[] arr, int l, int r, int[] temp) {

        if (l >= r) {
            return 0;
        }

        int mid = l + (r - l) / 2;

        int pairs = 0;

        pairs += mergesorting(arr, l, mid, temp);
        pairs += mergesorting(arr, mid + 1, r, temp);

        // Count reverse pairs before merging
        pairs += countCrossPairs(arr, l, mid, r);

        // Merge the two sorted halves
        merge(arr, l, mid, r, temp);

        return pairs;
    }

    private int countCrossPairs(int[] arr, int left, int mid, int right) {

        int pairs = 0;
        int rightPointer = mid + 1;

        for (int leftPointer = left; leftPointer <= mid; leftPointer++) {

            while (rightPointer <= right &&
                   arr[leftPointer] > 2L * arr[rightPointer]) {

                rightPointer++;
            }

            pairs += rightPointer - (mid + 1);
        }

        return pairs;
    }

    public void merge(int[] arr, int l, int mid, int r, int[] temp) {

        int left = l;
        int right = mid + 1;
        int index = l;

        while (left <= mid && right <= r) {

            if (arr[left] <= arr[right]) {
                temp[index++] = arr[left++];
            } else {
                temp[index++] = arr[right++];
            }
        }

        while (left <= mid) {
            temp[index++] = arr[left++];
        }

        while (right <= r) {
            temp[index++] = arr[right++];
        }

        for (int i = l; i <= r; i++) {
            arr[i] = temp[i];
        }
    }
}