import java.util.Scanner;

public class practical5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Permission Code: ");
        int code = sc.nextInt();
        sc.close();

        if (code < 1 || code > 7) {
            System.out.println("Invalid Code! Enter value between 1 and 7.");
            return;
        }

        if((code & 1) !=0){
            System.out.println("View : Yes");
        }else{
            System.out.println("View : No");
        }

        if((code & 2) !=0){
            System.out.println("Edit : Yes");
        }else{
            System.out.println("Edit : No");
        }

        if((code & 4) !=0){
            System.out.println("Delete : Yes");
        }
        else{
            System.out.println("Edit : No");
        }



    }

}