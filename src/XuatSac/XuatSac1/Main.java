package XuatSac.XuatSac1;

import XuatSac.XuatSac1.model.Customer;
import XuatSac.XuatSac1.model.Order;
import XuatSac.XuatSac1.model.Product;
import XuatSac.XuatSac1.model.ipml.discount.*;
import XuatSac.XuatSac1.model.ipml.notifilecation.EmailNotification;
import XuatSac.XuatSac1.model.ipml.notifilecation.NotificationService;
import XuatSac.XuatSac1.model.ipml.payment.*;
import XuatSac.XuatSac1.service.InvoiceGenerator;

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();
    static List<Order> orders = new ArrayList<>();

    static Map<Integer, PaymentMethod> payments = new HashMap<>();
    static Map<Integer, NotificationService> notifications = new HashMap<>();
    static Map<Integer, DiscountStrategy> discounts = new HashMap<>();

    public static void main(String[] args) {

        payments.put(1, new CODPayment());
        payments.put(2, new CreditCardPayment());
        payments.put(3, new MomoPayment());

        discounts.put(1, new PercentageDiscount());
        discounts.put(2, new FixedDiscount());
        discounts.put(3, new HolidayDiscount());

        notifications.put(1,new EmailNotification());
        notifications.put(2,new EmailNotification());

        while(true){

            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Thêm khách hàng");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Xem danh sách đơn hàng");
            System.out.println("5. Tính tổng doanh thu");
            System.out.println("6. Thêm phương thức thanh toán");
            System.out.println("7. Thêm chiến lược giảm giá");
            System.out.println("8. Thoát");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    addProduct();
                    break;

                case 2:
                    addCustomer();
                    break;

                case 3:
                    createOrder();
                    break;

                case 4:
                    showOrders();
                    break;

                case 5:
                    totalRevenue();
                    break;

                case 6:
                    addPaymentMethod();
                    break;

                case 7:
                    addDiscountStrategy();
                    break;

                case 8:
                    System.out.println("Thoát chương trình");
                    return;
            }
        }

    }
    static void addCustomer(){

        System.out.print("Tên: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("ĐT: ");
        String phone = sc.nextLine();

        customers.add(new Customer(name,email,phone));

        System.out.println("Đã thêm khách hàng");
    }
    static void addProduct(){

        System.out.print("Mã: ");
        String id = sc.nextLine();

        System.out.print("Tên: ");
        String name = sc.nextLine();

        System.out.print("Giá: ");
        double price = sc.nextDouble();
        sc.nextLine();

        products.add(new Product(id,name,price));

        System.out.println("Đã thêm sản phẩm " + id);
    }
    static void createOrder() {

        if (customers.isEmpty() || products.isEmpty()) {
            System.out.println("Chưa có khách hoặc sản phẩm");
            return;
        }

        Customer c = customers.get(0);
        Product p = products.get(0);

        Order order = new Order("ORD" + (orders.size() + 1), c);

        order.addProduct(p, 2);

        orders.add(order);

        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        NotificationService notificationService = notifications.get(1);

        PaymentMethod paymentMethod = payments.get(2);
        DiscountStrategy discountStrategy = discounts.get(1);

        System.out.println("=== HÓA ĐƠN ===");
        System.out.printf("Khách: %s\n", order.getCustomer().getName());

        System.out.println("Danh sách sản phẩm:");

        invoiceGenerator.generate(order);

        double totalOrder =  discountStrategy.applyDiscount(order.getTotalAmount());
        paymentMethod.pay(totalOrder);

        notificationService.send(order.getOrderId(), order.getCustomer().getName());
    }

    static void showOrders(){

        if(orders.isEmpty()){
            System.out.println("Chưa có đơn hàng");
            return;
        }

        System.out.println("Danh sách đơn hàng : " );

        for(Order o : orders){
            System.out.println(
                    o.getOrderId() + " - " +
                            o.getCustomer().getName() + " - " +
                            o.getTotalAmount()
            );
        }
    }

    static void totalRevenue(){

        double sum = 0;

        for(Order o : orders){
            sum += o.getTotalAmount();
        }

        System.out.println("Tổng doanh thu: " + sum);
    }

    static void addPaymentMethod(){

        int id = payments.size()+1;

        payments.put(id, new VNPayPayment());

        System.out.println("Đã thêm phương thức thanh toán VNPay");
    }

    static void addDiscountStrategy(){

        int id = discounts.size()+1;

        discounts.put(id,new VIPDisscount());

        System.out.println("Đã thêm chiến lược giảm giá 20%");
    }
}
