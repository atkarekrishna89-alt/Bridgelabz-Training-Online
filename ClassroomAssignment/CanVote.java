import java.util.Scanner;
public class CanVote{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        int [] age = new int[10];
        int n = age.length;

        System.out.print("Enter the values: ");
        for(int i=0;i<n;i++){
            age[i]=sc.nextInt();
        }
        sc.close();
        for(int i=0;i<n;i++){
            if(age[i]<0){
                System.out.println("Invalid age");
            }
            else if(age[i]<18){
                System.out.println("The student with "+age[i]+" cannot vote");
            }else{
                System.out.println("The student with "+age[i]+" can vote");
            }
        }
    }
}