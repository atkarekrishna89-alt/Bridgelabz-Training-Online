public class pratical2 {
    public static void main(String[] args) {

        int[] readings = {4, -15, 6, 9, 7, 11};

        // Initialize boolean variable
        boolean spike = false;
        int glitch=0;
        int spiket=1;
        int spiketemp=0;
        // Traverse the array
        for( int i=0;i<readings.length;i++){
            if(readings[i]<-10){
                glitch=readings[i];
                continue;
            }
            
            if(readings[i]>=8){
                spike=true;
                spiket=i+1;
                spiketemp=readings[i];
                break;
            }
        }
        
        System.out.println("Skipped Glitch: "+glitch+"C");
        System.out.println("Danger spike halted at Reading "+spiket+"("+spiketemp+"C )");

    }
}
