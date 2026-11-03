package s1.lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Invoice {
    public static final List<String> DATABASE = new ArrayList<>();
    public static final List<String> FILES = new ArrayList<>();

    private String number;
    private String customerEmail;
    private List<InvoiceItem> items = new ArrayList<>();

    public Invoice(String number, String customerEmail) {
        this.number = number;
        this.customerEmail = customerEmail;
    }

    public void addItem(String name, double price, int qty) {
        items.add(new InvoiceItem(name, price, qty));
    }

    public List<InvoiceItem> getItems() { return items; }

    //  الحساب
    public double calculateTotal() {
        double sum = 0;
        for (InvoiceItem it : items) {
            sum += it.getPrice() * it.getQty();
        }
        if (sum > 1000) {
            sum = sum * 0.95;
        }
        return sum * 1.15;
    }

    //   الطباعة
    public String printInvoice() {
        StringBuilder sb = new StringBuilder();
        sb.append("INVOICE ").append(number).append("\n");
        for (InvoiceItem it : items) {
            sb.append(String.format(Locale.US, "%s x%d = %.2f\n",
                    it.getName(), it.getQty(), it.getPrice() * it.getQty()));
        }
        sb.append(String.format(Locale.US, "TOTAL: %.2f", calculateTotal()));
        String text = sb.toString();
        System.out.println(text);
        return text;
    }

    //   الحفظ
    public void saveToDatabase(String type) {
        String line = String.format(Locale.US, "%s;%s;%.2f", number, customerEmail, calculateTotal());
        if (type.equals("DATABASE")) {
            DATABASE.add(line);
        } else {
            FILES.add(line);
        }
    }

    //   الإرسال بالبريد
    public String sendEmail() {
        String text = printInvoice();
        String message = "To: " + customerEmail + "\nSubject: Invoice " + number + "\n" + text;
        System.out.println("Sending email...");
        return message;
    }

    //   الإرسال بواتساب
    public String sendwhatsapp() {
        String text = printInvoice();
        String message = "To: sendwhatsapp\nSubject: Invoice " + number + "\n" + text;
        System.out.println("Sending sendwhatsapp...");
        return message;
    }
}
