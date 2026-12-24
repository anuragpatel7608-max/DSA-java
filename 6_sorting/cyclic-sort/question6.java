// 41. First Missing Positive
class Solution {
    public int firstMissingPositive(int[] nums) {
        int i=0;
        while(i<nums.length){
            //ignore the negative because positive is asked 
            //ignore the number which are greater than then array length
            //ignore the swaping if both swaping array record is same
            if((nums[i] <= nums.length && nums[i] >0) && nums[i] != i+1 && nums[i] !=nums[nums[i]-1] ) {
                int correctIndex =nums[i]-1;
                int temp =nums[i];
                nums[i]=nums[correctIndex];
                nums[correctIndex]=temp;
            }else{
                i++;
            }
        }
        i=0;
        while(i<nums.length){
            if(i+1!=nums[i]){
                return i+1;
            }
            i++;
        }

        return i+1;
    }
}