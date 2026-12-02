class Solution {
    public void rotate(int[] nums, int k) {

    int n = nums.length;
    k = k % n;
     
     reverse(nums,n-k,n-1);
     reverse(nums,0,n-k-1);
     reverse(nums,0,n-1);

    }

    public void reverse(int []nums,int a,int b){

        int left = a;
        int right = b;

        while(left<right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }

    }
}

