// 268. Missing Number

class Solution {
    public int missingNumber(int[] nums) {
        int i=0;
        while(i<nums.length){
            if(nums[i] !=nums.length && nums[i] != i ) {
                int correctIndex =nums[i];
                int temp =nums[i];
                nums[i]=nums[correctIndex];
                nums[correctIndex]=temp;
            }else{
                i++;
            }
        }
        i=0;
        while(i<nums.length){
            if(i!=nums[i]){
                return i;
            }
            i++;
        }

        return i;

        
        // long n =nums.length;
        // long actualSum = n*(n+1)/2;
        // long sum=0;
        // for(int i=0;i<nums.length;i++){
        //     sum+=nums[i];
        // }

        // return (int)(actualSum -sum);

    }
}