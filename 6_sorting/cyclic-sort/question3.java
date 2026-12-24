// 287. Find the Duplicate Number
class Solution {
    public int findDuplicate(int[] nums) {
        int i=0;
        while(i<nums.length){
            if(nums[i] != i+1 && nums[nums[i]-1] !=nums[i]) {
                int correctIndex =nums[i]-1;
                int temp =nums[i];
                nums[i]=nums[correctIndex];
                nums[correctIndex]=temp;
            }else{
                i++;
            }
        }
        i=0;
        int ans =i;
        while(i<nums.length){
            if(i+1 != nums[i]){
                ans= nums[i];
                break;
            }
            i++;
        }
        return ans;
    }
}
