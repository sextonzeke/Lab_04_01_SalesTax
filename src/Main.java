//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        double purchasePrice = 100;
        final double SALES_TAX_RATE = 0.05; // tax rate is 5%
        double salesTax = purchasePrice * SALES_TAX_RATE;
        double totalPrice = purchasePrice + salesTax;


        System.out.println("Purchase Price: " + purchasePrice);
        System.out.println("Total sales tax: " + salesTax);
        System.out.println("Total price: " + totalPrice);

    }
}