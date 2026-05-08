package one;

public class Item {
    String name;
    float basePrice;
    int quantity;

    public Item(String name, float basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public float getSubtotal(float vatRate) {
        return (basePrice * vatRate) * quantity;
    }

    public float getVatOnly(float vatRate) {
        return (basePrice * (vatRate - 1)) * quantity;
    }
}

