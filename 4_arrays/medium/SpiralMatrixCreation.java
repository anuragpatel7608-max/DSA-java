//59. Spiral Matrix II

class Solution {
    public int[][] generateMatrix(int n) {
        int[][] matrix =new int[n][n];

        int endStarting =n-1/2;
        int start =0;
        int val =1;
        while(start <= endStarting){
            int top = start;
            int bottom = n - 1 - start;
            int left = start;
            int right = n - 1 - start;

            // only one block in matrix
            if (left == right && top== bottom) {
                matrix[top][top] =val;
                return matrix;
            }
            int[] counter = {top, left};
            String action = "top";

            traverse:
            while (true) {

                switch (action) {

                    case "top":

                        matrix[counter[0]][counter[1]]=val++;

                        if (counter[1] == right) {
                            action = "right";
                            counter[0]++;
                        } else {
                            counter[1]++;
                        }
                        break;

                    case "right":

                        matrix[counter[0]][counter[1]]=val++;

                        if (counter[0] == bottom) {
                            action = "bottom";
                            counter[1]--;
                        } else {
                            counter[0]++;
                        }
                        break;

                    case "bottom":

                        matrix[counter[0]][counter[1]]=val++;

                        if (counter[1] == left) {
                            action = "left";
                            counter[0]--;
                        } else {
                            counter[1]--;
                        }
                        break;

                    case "left":

                        if (counter[0] == top ) {
                            break traverse;
                        }

                        matrix[counter[0]][counter[1]]=val++;
                        counter[0]--;
                        break;
                }
            }

            start++;
        }
        return matrix;
    }
}