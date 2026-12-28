import java.util.Scanner;
public class Priority{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter details:- ");
        System.out.print("Is Fragile :- ");
        String fragile = sc.nextLine();
        System.out.print("Is perishable:- ");
        String perish = sc.nextLine();
        System.out.print("Is express parcel:- ");
        String express = sc.nextLine();
        System.out.print("Enter distance:- ");
        int distance = sc.nextInt();
        sc.close();

        int score = 0;
        if(fragile.equalsIgnoreCase("yes")){
            score+=40;
        }
        if(perish.equalsIgnoreCase("yes")){
            score+=50;
        }
        if(express.equalsIgnoreCase("yes")){
            score+=30;
        }
        if(distance > 200){
            score+=20;
        }

        if(score >= 80){
            System.out.print("Priority Score: "+score+" Tier : Tier 1 - Urgent");
        }
        else if(score>=40){
            System.out.print("Priority Score: "+score+" Tier : Tier 2 - Fast");
        }else{
            System.out.print("Priority Score: "+score+" Tier : Tier 3 - Standard");
        }
    }
}