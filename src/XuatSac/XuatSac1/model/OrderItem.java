package XuatSac.XuatSac1.model;

import Kha.Kha1.Customer;

public class OrderItem {
    private String orderId;
    private String custemerName;
    private double totalAmount;

    public OrderItem(String orderId, String custemerName, double totalAmount) {
        this.orderId = orderId;
        this.custemerName = custemerName;
        this.totalAmount = totalAmount;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustemerName() {
        return custemerName;
    }

    public void setCustemerName(String custemerName) {
        this.custemerName = custemerName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }


    @Override
    public String toString() {
        return "OrderItem{" +
                "orderId='" + orderId + '\'' +
                ", custemerName='" + custemerName + '\'' +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
