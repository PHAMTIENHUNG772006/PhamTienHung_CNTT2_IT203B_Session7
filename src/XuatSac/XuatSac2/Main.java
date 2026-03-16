package XuatSac.XuatSac2;

import XuatSac.XuatSac1.model.Customer;
import XuatSac.XuatSac1.model.Order;
import XuatSac.XuatSac1.model.Product;
import XuatSac.XuatSac1.model.ipml.discount.DiscountStrategy;
import XuatSac.XuatSac1.model.ipml.notifilecation.NotificationService;
import XuatSac.XuatSac1.model.ipml.payment.PaymentMethod;
import XuatSac.XuatSac1.service.InvoiceGenerator;

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();
    static List<Order> orders = new ArrayList<>();

    static SalesChannelFactory factory;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Chọn kênh bán");
            System.out.println("2. Thêm sản phẩm");
            System.out.println("3. Thêm khách hàng");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Xem danh sách đơn hàng");
            System.out.println("6. Tính tổng doanh thu");
            System.out.println("7. Thoát");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    chooseChannel();
                    break;

                case 2:
                    addProduct();
                    break;

                case 3:
                    addCustomer();
                    break;

                case 4:
                    createOrder();
                    break;

                case 5:
                    showOrders();
                    break;

                case 6:
                    totalRevenue();
                    break;

                case 7:
                    return;
            }
        }
    }

    static void chooseChannel() {

        System.out.println("Chọn kênh bán:");
        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. Store POS");

        int channel = sc.nextInt();

        factory = SalesChannelFactoryCreator.createFactory(channel);

        if(channel == 1) System.out.println("Bạn đã chọn Website");
        if(channel == 2) System.out.println("Bạn đã chọn Mobile App");
        if(channel == 3) System.out.println("Bạn đã chọn Store POS");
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

        System.out.println("Đã thêm sản phẩm");
    }

    static void createOrder(){

        if(factory == null){
            System.out.println("Vui lòng chọn kênh bán trước!");
            return;
        }

        if(customers.isEmpty() || products.isEmpty()){
            System.out.println("Chưa có khách hoặc sản phẩm");
            return;
        }

        Customer c = customers.get(0);
        Product p = products.get(0);

        Order order = new Order("ORD"+(orders.size()+1),c);
        order.addProduct(p,1);

        orders.add(order);

        DiscountStrategy discount = factory.createDiscount();
        PaymentMethod payment = factory.createPayment();
        NotificationService notification = factory.createNotification();

        InvoiceGenerator invoice = new InvoiceGenerator();

        System.out.println("\n=== HÓA ĐƠN ===");
        System.out.println("Khách: "+c.getName());

        invoice.generate(order);

        double total = discount.applyDiscount(order.getTotalAmount());

        payment.pay(total);

        notification.send(order.getOrderId(),c.getName());
    }

    static void showOrders(){

        for(Order o : orders){

            System.out.println(
                    o.getOrderId()+" - "+
                            o.getCustomer().getName()+" - "+
                            o.getTotalAmount()
            );
        }
    }

    static void totalRevenue(){

        double sum = 0;

        for(Order o : orders){
            sum += o.getTotalAmount();
        }

        System.out.println("Tổng doanh thu: "+sum);
    }
}