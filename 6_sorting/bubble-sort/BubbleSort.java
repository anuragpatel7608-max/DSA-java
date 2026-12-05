import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        // int[] arr ={5,4,3,2,1};
        int[] arr ={-1,-9 ,-10 ,-11 ,-111};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void bubbleSort(int[] arr){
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
