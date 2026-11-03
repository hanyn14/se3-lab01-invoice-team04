package s1.lab2;

import java.util.Locale;

/** صنف التنسيق. */
public class InvoiceFormatter {
    public String format(Invoice invoice, double total) {
        StringBuilder sb = new StringBuilder();
        sb.append("INVOICE ").append(invoice.getNumber()).append("\n");
        for (InvoiceItem it : invoice.getItems()) {
            sb.append(String.format(Locale.US, "%s x%d = %.2f\n",
                    it.getName(), it.getQty(), it.getPrice() * it.getQty()));
        }
        sb.append(String.format(Locale.US, "TOTAL: %.2f", total));
        return sb.toString();
    }
}
