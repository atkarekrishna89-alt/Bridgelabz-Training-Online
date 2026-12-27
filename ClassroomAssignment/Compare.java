
public class Compare {
    public static void main(String[] args){
        int[] arr = {10,-23,12,32,10};
        int n = arr.length;
        int start = arr[0];
        int end =arr[n-1];
        for( int i=0;i<arr.length;i++){
            if(arr[i]>0){
                if(arr[i] % 2 == 0){
                    System.out.println("The number is positive and even");
                }else{
                    System.out.println("The number is positive and odd");
                }
            }
            else{
                System.out.println("The number is negative");
            }
        }

        if(start==end){
            System.out.println("the start and end are equal");
        }else if(start>end){
            System.out.println("The start is greater than end");
        }else{
            System.out.println("the start is smaller than end");
        }

        
    }
}
