
public class MaxProfit {
    public static void main(String[] args) {

        int arr[] = {90, 40, 70, 20, 100, 30, 120};

        int left = 0;
        int right = 1;

        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;

        while (right < arr.length) {

            if (arr[right] < arr[left]) {
                left = right;
            }

            else {
                int profit = arr[right] - arr[left];

                if (profit > maxProfit) {
                    maxProfit = profit;
                    buyPrice = arr[left];
                    sellPrice = arr[right];
                }
            }

            right++;
        }

        System.out.println("Maximum Profit: Rs " + maxProfit);
        System.out.println("Buy Price: Rs " + buyPrice);
        System.out.println("Sell Price: Rs " + sellPrice);
    }
}
