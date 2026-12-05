// // class Solution {
// //     public int subarraySum(int[] nums, int k) {
        
// //        int n=nums.length;
// //        int left=0;
// //        int right=0;
// //        int sum=nums[0];
// //        int countlen=0;
// //       while(right<n){
       
// //        while(left<=right && sum>k){
// //         sum-=nums[left];
// //         left++;
// //        }
    
// //        if(sum==k){
// //         countlen++;

// //        }
// //        right++;
// //        if(right<n){
// //         sum+=nums[right];
// //        }

// //       }
// //      return countlen;
// //     }
// // }
// class Solution {
//     public int subarraySum(int[] nums, int k) {
//         int n = nums.length;
//         int left = 0, right = 0;
//         int sum = 0;   // start with 0
//         int count = 0;

//         while (right < n) {
//             sum += nums[right];   // include current element

//             // shrink from left if sum > k
//             while (left <= right && sum > k) {
//                 sum -= nums[left];
//                 left++;
//             }

//             // check sum == k
//             if (sum == k) {
//                 count++;
//             }

//             right++;  // move right pointer
//         }

//         return count;
//     }
// }

class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            sum += nums[i];

            int rem = sum - k;

            if (map.containsKey(rem)) {
                count += map.get(rem);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}