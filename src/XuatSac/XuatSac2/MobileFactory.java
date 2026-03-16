package XuatSac.XuatSac2;

import XuatSac.XuatSac1.model.ipml.discount.DiscountStrategy;
import XuatSac.XuatSac1.model.ipml.discount.HolidayDiscount;
import XuatSac.XuatSac1.model.ipml.notifilecation.NotificationService;
import XuatSac.XuatSac1.model.ipml.notifilecation.SMSNotification;
import XuatSac.XuatSac1.model.ipml.payment.MomoPayment;
import XuatSac.XuatSac1.model.ipml.payment.PaymentMethod;

public class MobileFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new HolidayDiscount();
    }

    @Override
    public PaymentMethod createPayment() {
        return new MomoPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new SMSNotification();
    }
}
