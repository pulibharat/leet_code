class Solution {
    public int[] rearrangeArray(int[] nums) {
    int p=0,n= 1;
    //new array
    int[] result = new int[nums.length];
    
    for(int i=0;i<nums.length;i++){
        if(nums[i]>0){
            result[p]=nums[i];
            p+=2;
        }
        else{
            result[n]=nums[i];
            n+=2; 
        }
    }
    return result;
    

    








    }
}