package s1.lab2;

/** صنف الحساب. */
public class PriceCalculator {
    public double calculateTotal(Invoice invoice) {
        double sum = 0;
        for (InvoiceItem it : invoice.getItems()) {
            sum += it.getPrice() * it.getQty();
        }
        if (sum > 1000) {
            sum = sum * 0.95;
        }
        return sum * 1.15;
    }
}
