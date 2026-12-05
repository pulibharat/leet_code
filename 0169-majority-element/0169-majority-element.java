// class Solution {
//    public int majorityElement(int[] nums) {
   
//    int n=nums.length;
//    int count=0;
//    int el=0;

//    for(int i=0;i<n;i++){

//     if(count==0){
//        el=nums[i];
//         count=1;
//     }
//     else if(el==nums[i]){
//     count++;
//    }
//    else{
//     count-=1;
//    }
//    }
    
//  int max=0;
// 		for(int i=0;i<n;i++){
// 			if(el==nums[i]){
// 				max++;
// 			}
// 		}
// 		if(max >n/2){
// 		return el;
// 				}
// 		return -1;
// 	}
// }


// Boyer-Moore Voting Algorithm

class Solution {
   public int majorityElement(int[] arr) {
   
      int n = arr.length;
      int cnt = 1;
      int el = arr[0];
      int number = 0;

      for(int i=0; i<n; i++){
         
         if(arr[i] == el){
            cnt++;
         }
         else{
            cnt --;
         }

         if( cnt == 0){
            cnt = 1;
            el = arr[i];
         }


      }
      cnt = 0;
      for(int i=0; i<n; i++){
        if(arr[i] == el){
           cnt++;
        }
      }
    
      if( cnt > (n/2)) return el;

      return -1;
   }
}



// class Solution {
//     public int majorityElement(int[] arr) {

//         int n = arr.length;
//         int cnt = 1;
//         int el = arr[0];

//         // Step 1: Find candidate
//         for (int i = 1; i < n; i++) {

//             if (arr[i] == el) {
//                 cnt++;
//             }
//             else {
//                 cnt--;
//             }

//             if (cnt == 0) {
//                 el = arr[i];
//                 cnt = 1;
//             }
//         }

//         // Step 2: Verify candidate
//         cnt = 0;

//         for (int i = 0; i < n; i++) {
//             if (arr[i] == el) {
//                 cnt++;
//             }
//         }

//         if (cnt > n / 2) {
//             return el;
//         }

//         return -1;
//     }
// }
