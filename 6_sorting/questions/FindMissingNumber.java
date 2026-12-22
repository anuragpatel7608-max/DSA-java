// 268. Missing Number

class Solution {
    public int missingNumber(int[] nums) {
        long n =nums.length;
        long actualSum = n*(n+1)/2;
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        return (int)(actualSum -sum);

    }
}