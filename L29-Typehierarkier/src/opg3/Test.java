package opg3;

import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        Product p1 = new Product(1,"produkt1", 10);
        Product p2 = new Product(2,"produkt2", 20);
        Product p3 = new Product(3,"produkt3", 30);
        Product p4 = new Product(4,"produkt4", 40);
        Product p5 = new Product(5,"produkt5", 50);

        Customer c1 = new Customer("navn1", LocalDate.of(1991, 1, 1));
        Customer c2 = new Customer("navn2", LocalDate.of(1992, 2, 2));
        Customer c3 = new Customer("navn3", LocalDate.of(1993, 3, 3));

        Order o1 = new Order(1);
        o1.createOrderLine(1, p1);
        o1.createOrderLine(2, p2);
        System.out.println("order 1 " + o1.orderPrice());

        Order o2 = new Order(2);
        o2.createOrderLine(3, p3);
        o2.createOrderLine(4, p4);
        System.out.println("order 2 " + o2.orderPrice());

        c1.addOrder(o1);
        c1.addOrder(o2);
        System.out.println("costumer 1 " + c1.totalBuy());

        Discount d1 = new PercentDiscount(15);
        c1.setDiscount(d1);
        System.out.println("costumer 1 price incl discount " + c1.totalBuyWithDiscount());

        Order o3 = new Order(3);
        o3.createOrderLine(1, p1);
        o3.createOrderLine(2, p2);

        Order o4 = new Order(4);
        o4.createOrderLine(3, p3);
        o4.createOrderLine(4, p4);

        Order o5 = new Order(5);
        o5.createOrderLine(5, p5);
        o5.createOrderLine(1, p1);

        Order o6 = new Order(6);
        o6.createOrderLine(10, p2);
        o6.createOrderLine(10, p3);

        c2.addOrder(o3);
        c2.addOrder(o4);
        c2.addOrder(o5);
        c2.addOrder(o6);
        System.out.println("customer 2 " + c2.totalBuy());

        Discount d2 = new FixedDiscount(250,1000);
        c2.setDiscount(d2);
        System.out.println("customer 2 price incl discount " + c2.totalBuyWithDiscount());

        c3.addOrder(o6);
        AgeDiscount d3 = new AgeDiscount(29);
        c3.setDiscount(d3);
        System.out.println("customer 3 " + c3.totalBuy() + "\n" + "cutomer 3 price incl discount " + c3.totalBuyWithDiscount());
    }
}
