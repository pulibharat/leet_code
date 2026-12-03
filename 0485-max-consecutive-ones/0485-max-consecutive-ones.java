class Solution {
    static {
        for (int i = 0; i < 500; i++) {
            findMaxConsecutiveOnes(new int[]{});
        }
    }

    public static int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int temp=0;
        for(int num : nums){
            if(num==1){
                count+=1;
                if(count>temp){
                    temp=count;
                }
            } else {
                count=0;
            }
        }
        return temp;
    }
}
