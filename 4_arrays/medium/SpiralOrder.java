//54. Spiral Matrix
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        ArrayList<Integer> ans = new ArrayList<>();

        int m = matrix.length;
        int n = matrix[0].length;

        int endStarting = (Math.min(m, n) - 1) / 2;

        int start = 0;

        while (start <= endStarting) {

            int top = start;
            int bottom = m - 1 - start;
            int left = start;
            int right = n - 1 - start;

            // Only one row remains
            if (top == bottom) {
                for (int j = left; j <= right; j++) {
                    ans.add(matrix[top][j]);
                }
                start++;
                continue;
            }

            // Only one column remains
            if (left == right) {
                for (int i = top; i <= bottom; i++) {
                    ans.add(matrix[i][left]);
                }
                start++;
                continue;
            }

            int[] counter = {top, left};
            String action = "top";

            traverse:
            while (true) {

                switch (action) {

                    case "top":

                        ans.add(matrix[counter[0]][counter[1]]);

                        if (counter[1] == right) {
                            action = "right";
                            counter[0]++;
                        } else {
                            counter[1]++;
                        }
                        break;

                    case "right":

                        ans.add(matrix[counter[0]][counter[1]]);

                        if (counter[0] == bottom) {
                            action = "bottom";
                            counter[1]--;
                        } else {
                            counter[0]++;
                        }
                        break;

                    case "bottom":

                        ans.add(matrix[counter[0]][counter[1]]);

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

                        ans.add(matrix[counter[0]][counter[1]]);
                        counter[0]--;
                        break;
                }
            }

            start++;
        }

        return ans;
    }
}
