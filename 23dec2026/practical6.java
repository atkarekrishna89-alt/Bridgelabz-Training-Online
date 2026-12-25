import java.util.Scanner;
public class practical6 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter marks: ");
        int s1=sc.nextInt();
        int s2=sc.nextInt();
        int s3=sc.nextInt();

        int totalscore=3*100;
        double score=(s1+s2+s3)/(totalscore)*10;

        if( score>=8.5){
            System.out.print("First Class with Distinction :|Score : "+score+"Percentage :"+score*10);
        }
        else if(score>=6.0){
            System.out.print("First Division :|Score : "+score+"Percentage :"+score*10);
        }
        else if (score>=4.0){
                System.out.print("Pass :|Score : "+score+"Percentage :"+score*10);
        }else if {
                System.out.print("Fail");
            }

        }
    }

