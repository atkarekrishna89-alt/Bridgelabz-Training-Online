import java.util.Scanner;
public class BMI {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the weight of the person: ");
        double weight = sc.nextDouble();
        System.out.print("Enter the height of the person( in cm ): ");
        double heightcm = sc.nextDouble();
        sc.close();

        double height = heightcm/100;
        double BMI = weight/(height*height);

        if(BMI <= 18.4){
            System.out.print("Under weight");
        }
        else if(BMI >= 18.5 || BMI <=24.9){
            System.out.print("Normal");
        } 
        else if(BMI >= 25.0 || BMI <= 39.9){
            System.out.print("Overweight");
        }
        else{
            
            System.out.print("Obese");
        }

    }
}
