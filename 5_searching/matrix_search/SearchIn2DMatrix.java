// 74. Search a 2D Matrix

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if(matrix[0][0] <= target && target <= matrix[matrix.length-1][matrix[0].length -1]){
            int srow=0 ,erow=matrix.length-1;
            while(srow < erow){
                int midrow =srow +(erow-srow)/2;
                if(matrix[midrow][0] == target){
                    return true;
                }else if(matrix[midrow][0] < target){
                    if(srow == midrow){
                        if(target <= matrix[midrow][matrix[midrow].length-1]){
                            erow =midrow;
                        }else{
                            srow =erow;
                        }
                    }else{
                        srow =midrow;
                    }
                }else{
                    erow=midrow-1;
                }
            }
            // now the erow == srow means that possible row in which the target can be found
            return binarySearch(matrix, erow, target);
            
        }
        return false;
    }
    public boolean binarySearch(int[][] mat ,int row ,int target){
        int s =0,e =mat[row].length-1;
        while(s<=e){
            int mid =s+(e-s)/2;
            if(mat[row][mid] == target){
                return true;
            }else if(target > mat[row][mid] ){
                s =mid+1;
            }else{
                e=mid-1;
            }
        }
        return false;
    }
}