// 349. Intersection of Two Arrays

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        bubbleSort(nums1);
        bubbleSort(nums2);
        ArrayList<Integer> list = new ArrayList<>();
        for(int i =0; i<nums2.length; i++){
            if(i!=0 && nums2[i]==nums2[i-1]){
                continue;
            }
            int res =binarySearch(nums1,0,nums1.length-1,nums2[i]);
            if(res!= -1){
                list.add(nums1[res]);
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
    public int binarySearch(int[] arr ,int s,int e,int target){
        
        if(s<=e){
            int mid =s+(e-s)/2;
            if(arr[mid]==target){
                return mid;
            }else{
                if(target > arr[mid]){
                   return binarySearch(arr, mid+1, e, target);
                }else{
                   return binarySearch(arr, s, mid-1, target);
                }
            }
        }
        return -1;
    }
    public void bubbleSort(int[] arr){
        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length -i-1;j++){
                if(arr[j] > arr[j+1]){
                    int tmp =arr[j];
                    arr[j] =arr[j+1];
                    arr[j+1] =tmp;
                    count++;
                }
            }
            if(count==0)
                break ;
        }
    }
}