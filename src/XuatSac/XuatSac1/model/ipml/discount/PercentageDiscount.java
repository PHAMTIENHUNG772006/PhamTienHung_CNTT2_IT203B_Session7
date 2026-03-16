package XuatSac.XuatSac1.model.ipml.discount;


public class PercentageDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalAmount) {
        System.out.println("Đã giảm 10%");
        double result = totalAmount - (totalAmount * 0.01);
        return result;
    }
}
