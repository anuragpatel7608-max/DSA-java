// 167. Two Sum II - Input Array Is Sorted

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int s=0 ,e=numbers.length-1;
        for(int i=0;i<numbers.length;i++){
            int sum=numbers[s] + numbers[e];
            if(sum == target){
                return new int[]{s+1,e+1};
            }else if(sum > target){
                e--;
            }else{
                s++;
            }
        }
    return null;
    }
}