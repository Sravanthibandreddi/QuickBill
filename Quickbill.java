public class Main {
    public static void main(String[] args) {
        String customerName = "Sravanthi";
        String itemName = "USB Hub";
        int quantity = 2;
        double unitPrice = 500.0;
        double gstRate = 0.18;

        double subtotal = Math.round((quantity * unitPrice) * 100.0) / 100.0;
        double gstAmount = Math.round((subtotal * gstRate) * 100.0) / 100.0;
        double grandTotal = Math.round((subtotal + gstAmount) * 100.0) / 100.0;

        System.out.println("=== QUICKBILL INVOICE OUTPUT ===");
        System.out.println("Customer   : " + customerName);
        System.out.println("Item       : " + itemName + " x " + quantity + " @ Rs." + unitPrice);
        System.out.println("Subtotal   : Rs." + subtotal);
        System.out.println("GST (18%)  : Rs." + gstAmount);
        System.out.println("Grand Total: Rs." + grandTotal);
    }
}
