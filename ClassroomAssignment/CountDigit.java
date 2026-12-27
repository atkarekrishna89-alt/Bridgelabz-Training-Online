import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number: ");
    long num = sc.nextLong();
    sc.close();

    int count =0;
    long originalnumber =num;

    while(originalnumber!=0){
        count++;
        originalnumber = originalnumber/10;
    }
    System.out.print(count+" digits are in "+num);
  }
}
