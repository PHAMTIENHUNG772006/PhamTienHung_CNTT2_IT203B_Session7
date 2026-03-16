package XuatSac.XuatSac1.model.ipml.discount;

public class VIPDisscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalAmount) {
        double result = totalAmount - (totalAmount * 0.02);
        return result;
    }
}
