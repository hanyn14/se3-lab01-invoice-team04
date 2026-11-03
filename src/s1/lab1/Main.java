package s1.lab1;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Invoice inv1 = new Invoice("INV-1", "lina@uni.edu");
        inv1.addItem("Book", 100, 2);
        run(inv1, "DATABASE", Invoice.DATABASE);

        Invoice inv2 = new Invoice("INV-2", "omar@uni.edu");
        inv2.addItem("Computer", 1200, 1);
        run(inv2, "FILES", Invoice.FILES);
    }

    private static void run(Invoice inv, String type, List<String> store) {
        inv.printInvoice();
        inv.saveToDatabase(type);
        System.out.println(store);
        inv.sendEmail();
        inv.sendwhatsapp();
        System.out.printf(java.util.Locale.US, "Total: %.2f%n", inv.calculateTotal());
        System.out.println("-----");
    }
}
