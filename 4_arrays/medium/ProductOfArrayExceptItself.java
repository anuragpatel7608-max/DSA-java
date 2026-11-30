// 238. Product of Array Except Self
// 
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] help =new int[nums.length];
        help[0]=1;
        int product=1;
        for(int i=1;i<nums.length;i++){
            product *=nums[i-1];
            help[i]=product;
        }
        product=1;
        for(int i=nums.length-2;i>=0;i--){
            product *=nums[i+1];
            help[i]=product *help[i];
        }

        return help;
    }
} 