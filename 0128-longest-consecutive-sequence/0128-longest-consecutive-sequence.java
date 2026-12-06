// import java.util.*;

// class Solution {

//     public int longestConsecutive(int[] nums) {
//         int n = nums.length;
//         if (n == 0) return 0;

//         Arrays.sort(nums);

//         int maxlen = 1;
//         int cnt = 1;

//         int lastel = nums[0];

//         for (int i = 1; i < n; i++) {

//             // If consecutive
//             if (nums[i] == lastel + 1) {
//                 cnt++;
//                 lastel = nums[i];
//             }

//             // If duplicate → skip
//             else if (nums[i] == lastel) {
//                 continue;
//             }

//             // Not consecutive → reset
//             else {
//                 cnt = 1;
//                 lastel = nums[i];
//             }

//             maxlen = Math.max(maxlen, cnt);
//         }

//         return maxlen;
//     }
// }


// class Solution {


//         private boolean search(int []a ,int ne){
//         for(int i=0;i<a.length;i++){
//             if(a[i]==ne){
//                 return true;
//             }

//         }
//         return false;
//     }

//     public int longestConsecutive(int[] nums) {
//         int n =nums.length;
//        if(nums.length == 0) return 0;
//         int maxlen=1;

//        for(int i=0;i<n;i++){
//         int x =nums[i];
//       int cnt=1;
//         while(search(nums,x+1)==true){
//             x+=1;
//             cnt+=1;
//             maxlen=Math.max(maxlen,cnt);
//         }

//        }
//     return maxlen;}
// }



// import java.util.*;

// class Solution {

//     public int longestConsecutive(int[] arr) {
//         int n = arr.length;
//         if (n == 0) return 0;

//         HashSet<Integer> set = new HashSet<>();

//         for(int x : arr){
//            set.add(x);
//         }

//         // using the collesetion contains
        
//         int cnt = 0;
//         int max = 0;
        
//         for( int num : arr){

//           if( !set.contains(num-1)){
        
//             int x = num;
//             cnt = 0;

//             while( set.contains(x)){
//                 cnt ++;
//                 x++;
//             }

//             max = Math.max(max,cnt);

//           }

//         }
//     return max ;
//     }
// }



import java.util.*;

class Solution {

    public int longestConsecutive(int[] arr) {
        int n = arr.length;

        if (n == 0) return 0;

        HashSet<Integer> set = new HashSet<>();

        for (int x : arr) {
            set.add(x);
        }

        int cnt = 0;
        int max = 0;

        for (int num : set) {

            // Start only from the beginning of a sequence
            if (!set.contains(num - 1)) {

                int x = num;
                cnt = 0;

                while (set.contains(x)) {
                    cnt++;
                    x++;
                }

                max = Math.max(max, cnt);
            }
        }

        return max;
    }
}
