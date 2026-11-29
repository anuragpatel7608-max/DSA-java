import java.util.Arrays;

public class SortedMatrixSearch {
    public static void main(String[] args) {
        int[][] mat ={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        System.out.println(Arrays.toString(matrixSearch(mat, 14)));
    }

    public static int[] matrixSearch(int[][] mat ,int target){
        if(mat[0][0] <= target && target <= mat[mat.length-1][mat[0].length -1]){
            int srow=0 ,erow=mat.length-1;
            while(srow < erow){
                int midrow =srow +(erow-srow)/2;
                if(mat[midrow][0] == target){
                    return new int[]{midrow,0};
                }else if(mat[midrow][0] < target){
                    if(srow == midrow){
                        if(target <= mat[midrow][mat[midrow].length-1]){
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
            int retAns =binarySearch(mat, erow, target);
            if(retAns !=-1){
                return new int[]{erow,retAns};
            }
        }
        return new int[]{-1,-1};
    }

    public static int binarySearch(int[][] mat ,int row ,int target){
        int s =0,e =mat[row].length-1;
        while(s<=e){
            int mid =s+(e-s)/2;
            if(mat[row][mid] == target){
                return  mid;
            }else if(target > mat[row][mid] ){
                s =mid+1;
            }else{
                e=mid-1;
            }
        }
        return -1;
    }
}
