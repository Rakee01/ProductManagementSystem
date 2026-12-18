public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Mechanical Keyboard");
        products[0].setCategory("Electronics");
        products[0].setPrice(32000.0);

        products[1] = new Product("Desk Lamp", "Lighting", 12500.0);

        products[2] = new Product();
        products[2].setName("Sketchbook");
        products[2].setCategory("Stationery");
        products[2].setPrice(2800.0);

        products[3] = new Product("Wireless Mouse", "Electronics", 19500.0);

        products[4] = new Product("Thermal Mug", "Kitchen", 8900.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}
