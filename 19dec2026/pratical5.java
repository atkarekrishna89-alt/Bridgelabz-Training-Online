public class pratical5{
    public static void main(String[] args){
        int[] parcel={1,2,4,5,6};
        
        int n= parcel.length;
        int missing=0;
        int expected= n*(n+1)/2;
        int actual=0;
        
        for(int i=0;i<n;i++){
            actual=parcel[i]+actual;
        }
        
        missing=actual-expected;
        
        System.out.print("Missed parcel: "+missing);
    }
}
