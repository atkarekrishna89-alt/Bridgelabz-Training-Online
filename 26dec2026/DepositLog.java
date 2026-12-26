
public class DepositLog{
    public static void main(String [] args){
        int[] log = {500,0,1200,400,99999,300};
        int n = log.length;
        int total = 0;

        for (int i=0;i<n;i++){
            if( log[i] == 0){
                System.out.println("Skipped canceled slip !!! ");
            }
            if(log[i] >= 99999){
                System.out.println("Emergency Freeze Triggered !!!");
                break;
            }
            total = total+log[i];

        }
        System.out.println("Audited Valid Total Rs. "+total);
    }
}