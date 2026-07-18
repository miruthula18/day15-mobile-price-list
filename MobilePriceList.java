public class MobilePriceList {
    public static void main(String[] args) {

        String[] mobiles = {"Samsung", "Redmi", "Realme", "Vivo", "Oppo"};
        int[] prices = {15000, 12000, 14000, 18000, 17000};

        System.out.println("Mobile Price List");
        

        for (int i = 0; i < mobiles.length; i++) {
            System.out.println(mobiles[i] + " - $" + prices[i]);
        }
    }
}