public class Shipment {
    private String customerName;
    private String address;

    public Shipment(String customerName, String address) {
        this.customerName = customerName;
        this.address = address;
    }

    public void displayShipmentDetails() {
        System.out.println("Shipment Details:");
        System.out.println("Customer: " + customerName);
        System.out.println("Address: " + address);
    }
}
