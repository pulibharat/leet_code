

class Solution {
    public int[] findErrorNums(int[] nums) {

        int n = nums.length;
        int repeat = -1;
        int missing = -1;

        for (int i = 1; i <= n; i++) {

            int cnt = 0;

            for (int j = 0; j < n; j++) {

                if (i == nums[j]) {
                    cnt++;
                }
            }

            if (cnt == 2) {
                repeat = i;
            }

            else if (cnt == 0) {
                missing = i;
            }

            if (repeat != -1 && missing != -1) {
                break;
            }
        }

        return new int[]{repeat, missing};
    }
}
