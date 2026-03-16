package XuatSac.XuatSac2;

import XuatSac.XuatSac1.model.ipml.discount.DiscountStrategy;
import XuatSac.XuatSac1.model.ipml.notifilecation.NotificationService;
import XuatSac.XuatSac1.model.ipml.payment.PaymentMethod;

public interface SalesChannelFactory {

    DiscountStrategy createDiscount();

    PaymentMethod createPayment();

    NotificationService createNotification();

}
