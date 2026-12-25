public class pattern{
    public static void main(String[] args){
        for(int i = 1; i <= 4; i++) {

            // Starting spaces
            for(int j = 1; j <= 4-i; j++) {
                System.out.print(" ");
            }

            // First star
            System.out.print("*");

            // Middle spaces आणि second star
            if(i > 1) {
                for(int j = 1; j <= 2*i-3; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }

            System.out.println();
        }

        for(int i=3;i>=1;i--){
            for(int j=1;j<=4-i;j++){
                System.out.print(" ");
            }

            System.out.print("*");

            if(i>1){
                for(int j=1;j<=2*i-3;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}