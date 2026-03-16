package XuatSac.XuatSac1.model.ipml.discount;

public class FixedDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double totalAmount) {
        double result = totalAmount - 50000;
        return result;
    }
}