public class InvoiceTest {
    public static void main(String[] args) {
        Invoice invoice1 = new Invoice("1234", "Hammer", 2, 14.95);
        Invoice invoice2 = new Invoice("5678", "Screwdriver", -5, 9.99);
        Invoice invoice3 = new Invoice("9012", "Wrench", 10, -12.50);
        
        System.out.println("Invoice 1:");
        System.out.println("Part Number: " + invoice1.getPartNumber());
        System.out.println("Description: " + invoice1.getPartDescription());
        System.out.println("Quantity: " + invoice1.getQuantity());
        System.out.println("Price per item: $" + invoice1.getPricePerItem());
        System.out.println("Invoice Amount: $" + invoice1.getInvoiceAmount());
        System.out.println("----------------------");
        System.out.println("Invoice 2 (- quantity):");
        System.out.println("Quantity: " + invoice2.getQuantity());
        System.out.println("Invoice Amount: $" + invoice2.getInvoiceAmount());
        System.out.println("----------------------");
        System.out.println("Invoice 3 (- price):");
        System.out.println("Price per item: $" + invoice3.getPricePerItem());
        System.out.println("Invoice Amount: $" + invoice3.getInvoiceAmount());
    }
}