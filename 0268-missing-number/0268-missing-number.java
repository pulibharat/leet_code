class Solution {
    public int missingNumber(int[] nums) {
        int a=0;
        int b=0;
        for(int num :nums){
         a+=num;
        }

        for(int i=1;i<=nums.length;i++){
            b+=i;
        }

        return b-a;
    } }
//         int n = arr.length + 1;
//         int xor1 = 0, xor2 = 0;

//         // XOR all array elements
//         for (int i = 0; i < n - 1; i++) {
//             xor2 ^= arr[i];
//         }

//         // XOR all numbers from 1 to n
//         for (int i = 1; i <= n; i++) {
//             xor1 ^= i;
//         }

//         // Missing number is the XOR of xor1 and xor2
//         return xor1 ^ xor2;
//     }