package one;

public class VATcalculator {
    public static float calculateGrandTotal(Item[] items, float vat) {
        float total = 0;
        for (Item item : items) {
            total += item.getSubtotal(vat);
        }
        return total;
    }
}

