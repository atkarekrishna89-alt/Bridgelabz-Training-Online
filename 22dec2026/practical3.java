public class practical3{
    public static void main(String[] args){
        int[] arr={0, 14, 0, 28, 9, 0, 35};

        int n = arr.length;
        int left=0;

        for(int right=0;right<n;right++){
           if(arr[right]!=0) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
            }
        }

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}