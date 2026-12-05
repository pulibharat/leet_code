// class Solution {
//     public void sortColors(int[] nums) {
//       int n=nums.length;
//       int cntz = 0, cnto = 0, cntt = 0;

//        for(int i=0;i<n;i++){
//        if(nums[i]==0){cntz++;}
//        else if(nums[i]==1){cnto++;}
//        else{ cntt++;}
//        } 
//      for(int j=0;j<cntz;j++){
//       nums[j]=0;
//      }
//      for(int j=cntz;j<cntz+cnto;j++){
//      nums[j]=1;
//      }
//       for(int j=cntz+cnto;j<n;j++){
//      nums[j]=2;
//      }    
//     }
// }

class Solution {
    public void sortColors(int[] arr) {
      int n=arr.length;

      int low = 0;
      int mid = 0;
      int high = n-1;

      while(mid <= high){
         
         if( arr[mid] == 0) {
            int temp = arr[low];
            arr[low] = arr[mid];
            arr[mid] = temp;
            mid++;
            low++;
         }

         else if( arr[mid] == 1){
            mid++;
         }

         else {
           
           int temp = arr[mid];
           arr[mid] = arr[high];
           arr[high] = temp;
           
           high--;

         }

      }


    }
}