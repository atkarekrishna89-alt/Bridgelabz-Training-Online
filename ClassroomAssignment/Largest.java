import java.util.Scanner;
public class Largest {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        long num = sc.nextLong();
        sc.close();

        int maxDigit=10;
        int [] arr=  new int[maxDigit];
        int index=0;

        for(int i=0;i<num;i++){
           int digit = (int) num%10;
           arr[index]=digit;
           num = num/10;
           index++;

        }

       int largest = Integer.MIN_VALUE;
       int secondLargest = Integer.MIN_VALUE;

        for (int i : arr) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        // Return -1 if no distinct second largest element exists
        System.out.println("The largest element is : "+largest);
        System.out.println("The second largest element is : "+secondLargest);
    }


    }


