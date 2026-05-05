public class Main {
    public static void main(String[] args) {
        // 1. Buat daftar belanjaan (Array of Invoice)
        Invoice inv1 = new Invoice("Laptop", 1, 15000000);
        Invoice inv2 = new Invoice("Mouse", 2, 150000);
        Invoice[] listBelanja = {inv1, inv2};

        // 2. Buat objek Employee
        Employee emp = new Employee(54321, "Herda", 20000000, listBelanja);

        // 3. Tampilkan semua informasi secara polimorfis
        emp.display();
    }
}