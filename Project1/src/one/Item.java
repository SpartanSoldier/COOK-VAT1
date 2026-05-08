package one;

public class Item {
    String name;
    float basePrice;
    int quantity;
    boolean isVatable; // 1. Add this variable

    // 2. Update the constructor to include 'boolean isVatable'
    public Item(String name, float basePrice, boolean isVatable) {
        this.name = name;
        this.basePrice = basePrice;
        this.isVatable = isVatable;
    }

    // 3. Update the subtotal logic
    public float getSubtotal(float vatRate) {
        float rateToApply = isVatable ? vatRate : 1.0f;
        return (basePrice * rateToApply) * quantity;
    }

    // 4. Update the VAT logic
    public float getVatOnly(float vatRate) {
        if (!isVatable) return 0.0f;
        return (basePrice * (vatRate - 1)) * quantity;
    }
}
