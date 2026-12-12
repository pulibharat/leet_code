// class Solution {
//     public int[] findMissingAndRepeatedValues(int[][] grid) {
        
//         int n = grid.length;
//         int m = grid[0].length;

//         int tel= n * m;

//         int[] hash = new int[m];


//         int cnt = 0;
//         int repeat = -1;
//         int missing = -1;

//         for(int[] arr : grid){
//           for(int i=0;i<m; i+++){
//           hash[arr[i]++];
//         }

//         for( int i=0; i<hash.length; i++){
          
//           if(hash[i] > 2) repeat = i;
//           if(hash[i] == 0) missing = i;

//           if(repeat != -1 && missing != -1) break;

//         }

//         return new int[repeat, missing];

//     }
// }


class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        int total = n * m;

        // Numbers range from 1 to total
        int[] hash = new int[total + 1];

        int repeat = -1;
        int missing = -1;

        // Count frequency of every number
        for (int[] arr : grid) {
            for (int i = 0; i < m; i++) {
                hash[arr[i]]++;
            }
        }

        // Find repeated and missing numbers
        for (int i = 1; i <= total; i++) {

            if (hash[i] == 2) {
                repeat = i;
            }

            if (hash[i] == 0) {
                missing = i;
            }
        }

        return new int[]{repeat, missing};
    }
}