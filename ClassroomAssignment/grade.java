import java.util.Scanner;
public class grade {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks of the subjects: ");
        int a= sc.nextInt();
        int b= sc.nextInt();
        int c= sc.nextInt();
        sc.close();

        double percentage = (a+b+c)/300*100;

        if( percentage >  80){
            System.out.print(" Grade A, Level 4 , above agency- normalized standard");
        }
        else if(percentage > 70  || percentage <79  ){
            System.out.print(" Grade B, Level 3 , at agency- normalized standard");
        }else if(percentage >60 || percentage <69){
            System.out.print(" Grade C, Level 2 ,below,but approaching agency- normalized standard");
        }else if(percentage>50 || percentage<59 ){
            System.out.print(" Grade D, Level 1 , well below agency- normalized standard");
        }
        else if(percentage>40 || percentage<49 ){
            System.out.print(" Grade E, Level -1 , too below agency- normalized standard");
        }else{
            
            System.out.print(" Grade R, Remedial standards");
        
        }
        
    }
}
