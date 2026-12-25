import java.util.Arrays;
public class Longestrun{
    public static void main(String[] args){
        int [] arr = {3,100,23,1,2,10,244,4,5,7,6};
        Arrays.sort(arr);
        int count=1;

        for(int i=0;i<arr.length-1;i++){
            if(arr[i]+1== arr[i+1]){
                count++;
            }
        }
        System.out.println("Longest Consecutive Run Length: "+count);
    }
}