import java.util.Arrays;
public class Selection {
    static void Selection1(int[]arr){
        for(int i=0;i<arr.length;i++){
            int last_index=arr.length-i-1;
            int maxIndex=getMaxIndex(arr,0,last_index);
            swap(arr, maxIndex,last_index);
        }
    }
    static  void swap(int[]arr,int first,int second){
        int temp=arr[first];
        arr[first]=arr[second];
        arr[second]=temp;
    }
    private static int getMaxIndex(int[]arr,int start,int end){
        int max=start;
        for(int i=start;i<=end;i++){
            if(arr[max]<arr[i]){
                max=i;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[]arr={-21,-56,-6,0,5,34,1234};
        Selection1(arr);
        System.out.println(Arrays.toString(arr));
    }
    
}
