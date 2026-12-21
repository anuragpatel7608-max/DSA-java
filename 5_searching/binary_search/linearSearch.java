// 1608. Special Array With X Elements Greater Than or Equal X

class Solution {
    public int specialArray(int[] nums) {
        int x =0;
        int max = Arrays.stream(nums).max().getAsInt();
        while(x<=max){
            int count=0;
            boolean flag =true;
            for(int i=0;i<nums.length;i++){
                if(nums[i]>=x){
                    count++;
                }if(count > x){
                    flag=false;
                    break;
                }
            }
            if(flag){
                if(count==x){
                    return x;
                }
            }

            x++;
        }
        return -1;
    }

}