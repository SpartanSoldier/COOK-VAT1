package one;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        float fVAT = 1.2f;

        // Setup items
        Item[] items = {
        	    new Item("Chicken Pie", 3.5f, true),
        	    new Item("Ice Cream", 4f, true),
        	    new Item("Nappies", 10f, false), // No VAT
        	    new Item("Biscuits", 3.8f, true)
        	};

        // Get Quantities
        for (Item item : items) {
            System.out.println("How many " + item.name + "s would you like?");
            item.quantity = keyboard.nextInt();
        }

        // Display Total
        float total = VATcalculator.calculateGrandTotal(items, fVAT);
        System.out.printf("%nHere is the total after VAT: £%.2f%n", total);

        // Subtotals Question
        System.out.println("Would you like the subtotals? (Y/N)");
        char q1 = keyboard.next().charAt(0);
        if (q1 == 'Y' || q1 == 'y') {
            for (Item item : items) {
                System.out.printf("Subtotal (%s): £%.2f%n", item.name, item.getSubtotal(fVAT));
            }
        }

        // VAT Question
        System.out.println("Would you like the VAT subtotals? (Y/N)");
        char q2 = keyboard.next().charAt(0);
        if (q2 == 'Y' || q2 == 'y') {
            float totalVat = 0;
            for (Item item : items) {
                float v = item.getVatOnly(fVAT);
                System.out.printf("VAT on %ss: £%.2f%n", item.name, v);
                totalVat += v;
            }
            System.out.printf("Total VAT paid: £%.2f%n", totalVat);
        }

        System.out.println("Goodbye.");
        keyboard.close();
    }
}
