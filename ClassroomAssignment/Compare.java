import java.util.Scanner;
public class Compare {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the ages of 3 friends: ");
        int amarage = sc.nextInt();
        int akbarage = sc.nextInt();
        int anthonyage = sc.nextInt();

        System.out.print("Enter the height of three friends: ");
        int amarheight =sc.nextInt();
        int akbarheight =sc.nextInt();
        int anthonyheight =sc.nextInt();

        

        if(amarage < akbarage && amarage < anthonyage){
            System.out.println("Amar is Youngest among all");
        }
        else if(akbarage < amarage && akbarage < anthonyage){
            System.out.println("Akbar is Youngest among all");
        }else{
            System.out.println("Anthony is Youngest among all");
        }

        if(amarheight > akbarheight && amarheight > anthonyheight){
            System.out.println("Amar is Tallest among all");
        }else if(akbarheight > amarheight && akbarheight > anthonyheight){
            System.out.println("Akbar is Tallest among all");
        }else{
            System.out.println("Anthony is Tallest among all");
        }

        sc.close();
        
    }
}
