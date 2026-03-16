package XuatSac.XuatSac2;

import XuatSac.XuatSac1.model.ipml.discount.DiscountStrategy;
import XuatSac.XuatSac1.model.ipml.discount.PercentageDiscount;
import XuatSac.XuatSac1.model.ipml.notifilecation.EmailNotification;
import XuatSac.XuatSac1.model.ipml.notifilecation.NotificationService;
import XuatSac.XuatSac1.model.ipml.payment.CreditCardPayment;
import XuatSac.XuatSac1.model.ipml.payment.PaymentMethod;

public class WebsiteFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new PercentageDiscount();
    }

    @Override
    public PaymentMethod createPayment() {
        return new CreditCardPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new EmailNotification();
    }
}