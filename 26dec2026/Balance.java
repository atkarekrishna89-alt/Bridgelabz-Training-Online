public class Balance {
    public static void main(String[] args){
        int [] weights = {1, 7, 3,4, 10, 5, 6,4};

        int totalweight = 0;
        for(int i=0;i<weights.length;i++){
            totalweight += weights[i];
        }

        int leftsum=0;
        int rightsum=0;
        for(int i=0;i<weights.length;i++){

            rightsum = totalweight-leftsum-weights[i];

            if(leftsum == rightsum){
                System.out.print("Balance point: Slot "+(i+1)+" (Weight: "+weights[i]+" )");
            }
            leftsum +=weights[i];
        }
    }
}