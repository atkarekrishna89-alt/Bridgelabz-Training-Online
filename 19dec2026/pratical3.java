public class pratical3 {
    public static void main(String[] args){
        
        int [][] marks={
            {80,70,90},
            {60,80,70},
            {100,90,80}
        };
        
        double avgstudentmarks=0;
        double avgsubmarks=0;
        
        for(int i=0;i<3;i++){
             int sum1=0;
            
            for(int j=0;j<3;j++){
                sum1=sum1+marks[i][j];
            }
            
           avgstudentmarks=sum1/3;
           
           System.out.printf("Student %d Avg: %.2f%n", i + 1, avgstudentmarks);
        }
        
        for(int j=0;j<3;j++){
            int sum2=0;
            
            for(int i=0;i<3;i++){
                sum2=sum2+marks[i][j];
            }
            
            avgsubmarks=sum2/3;
            System.out.printf("Subject %d Avg: %.2f%n", j + 1, avgsubmarks);
        }
        
      
        
        
    }
}
