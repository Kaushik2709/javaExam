import java.util.Scanner;

class FoorOder {

    String foodItem;
    int itemPrice;
    int quantity;
    int totalCoast;
    int amount;
    Boolean orderPlaced;
    String[] arr = { "Pizza", "Burger", "Hotdog" };

    public void placeOrder(String foodItem, int quantity) {
        if (foodItem.equals(arr[0])) {
            itemPrice = 200;
        } else if (foodItem.equals(arr[1])) {
            itemPrice = 300;
        } else if (foodItem.equals(arr[2])) {
            itemPrice = 150;
        }
        this.foodItem = foodItem;
        this.quantity = quantity;

        totalCoast = itemPrice * quantity;
        orderPlaced = true;
        System.out.println("Oder placed" + foodItem + " quantity" + quantity + " total price is " + totalCoast);
    }

    public void viewOrderSummary() {
        if (orderPlaced) {
            System.out.println("-----------Order summary------------");
            System.out.println("Ordered item : " + foodItem);
            System.out.println("Quantity :" + quantity);
            System.out.println("Total coast of order :" + totalCoast);
        } else {
            System.out.println("Order is not placed ❌");
        }
    }

    public void makePayment(int amount) {
        if (orderPlaced) {
            if (amount >= totalCoast) {
                System.out.println("Here is your change: " + (amount - totalCoast));
            } else {
                System.out.println("Oder is not placed yeat");
            }
        }
    }

}

public class OnlineFoodOrder {
    public static void main(String[] args) {
        FoorOder order = new FoorOder();
        System.out.println("We have Pizza 200rs");
        System.out.println("We have Burger 300rs");
        System.out.println("We have Hotdog 150rs");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your required food");
        String foodItem = sc.nextLine();

        System.out.println("Enter your needed quantity");
        int quantity = sc.nextInt();

        order.placeOrder(foodItem, quantity);
        order.viewOrderSummary();

        System.out.println("Make your Payment");
        int payment = sc.nextInt();
        order.makePayment(payment);
        sc.close();
    }
}
