class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        // Set<List<Integer>> set = new HashSet<>();

        //   int n=nums.length;
        //   Arrays.sort(nums);
        //   for(int i=0;i<n;i++){
        //      Set<Integer> seta = new HashSet<>();
        //     for(int j=i+1;j<n;j++){
     
        //      int k = -(nums[i]+nums[j]);

        //        if(seta.contains(k)){
        //          List<Integer> temp = Arrays.asList(nums[i], nums[j], k);
        //             Collections.sort(temp);
        //             set.add(temp);
        //        }
        //        seta.add(nums[j]);
        //         }
        //     }
        //  return new ArrayList<>(set);

     List<List<Integer>> list = new ArrayList<>();
      int n =nums.length;
      Arrays.sort(nums);
         for(int i=0;i<n;i++){
        
        if(i>0 && nums[i]==nums[i-1]) continue; //i is fixed one ,we have to know when to use the if and while 
         int left=i+1;
         int right=n-1;

         while(left < right){
            int sum=nums[i]+nums[left]+nums[right];
            
            if(sum==0){
             list.add(Arrays.asList(nums[i],nums[left],nums[right]));
            left++;
            right--;
             while(left<right && nums[left]==nums[left-1]) left++;
             while(left<right && nums[right]==nums[right+1]) right--;
            }

            else if(sum<0){
                left++;
            }
            else{
                right--;
            }
         }

         }

    return list;
    }
}

