public class Employee implements Payable {
    private int registrationNumber;
    private String name;
    private int salaryPerMonth;
    private Invoice[] invoices;

    public Employee(int registrationNumber, String name, int salaryPerMonth, Invoice[] invoices) {
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;
    }

    public double getTotalInvoice() {
        double total = 0;
        for (Invoice inv : invoices) {
            total += inv.getPayableAmount();
        }
        return total;
    }

    @Override
    public double getPayableAmount() {
        return salaryPerMonth - getTotalInvoice();
    }

    public void display() {
        System.out.println("ID: " + registrationNumber);
        System.out.println("Nama: " + name);
        System.out.println("Gaji Awal: " + salaryPerMonth);
        System.out.printf("Total Belanja: %.0f\n", getTotalInvoice());
       System.out.printf("Gaji Bersih  : %.0f\n", getPayableAmount());
       
        System.out.println("===== Detail Belanja =====");

        for (Invoice inv : invoices) {
            inv.display();
        }
    }
}