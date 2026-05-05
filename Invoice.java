public class Invoice implements Payable {
    private String productName;
    private int quantity;
    private int pricePerItem;

    // Constructor
    public Invoice(String productName, int quantity, int pricePerItem) {
        this.productName = productName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    // Implementasi dari interface Payable
    @Override
    public double getPayableAmount() {
        return quantity * pricePerItem;
    }

    // Method untuk menampilkan detail invoice
    public void display() {
        System.out.println("Produk: " + productName);
        System.out.println("Jumlah: " + quantity);
        System.out.println("Harga per item: " + pricePerItem);
        System.out.printf("Total: %.0f\n", getPayableAmount());
        System.out.println("------------------------");
    }
}