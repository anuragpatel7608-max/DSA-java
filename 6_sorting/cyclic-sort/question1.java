// 448. Find All Numbers Disappeared in an Array

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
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
        ArrayList<Integer> ans =new ArrayList<>();
        i=0;
        while(i<nums.length){
            if(i+1 != nums[i]){
                ans.add(i+1);
            }
            i++;
        }
        return ans;
    }
}
