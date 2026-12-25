public class Streak{
    public static void main(String [] args){
        int[] arr={-2,1,-3,4,-1,2,1,5};

        int currentsum = arr[0];
        int maxSum = arr[0];

        for( int i=1;i<arr.length;i++){
            currentsum = Math.max(arr[i],currentsum+arr[i]);
            maxSum = Math.max(maxSum,currentsum);
        }
        System.out.print("Best unbroken streak is : "+maxSum);
    }
}
