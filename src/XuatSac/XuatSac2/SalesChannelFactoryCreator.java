package XuatSac.XuatSac2;

public class SalesChannelFactoryCreator {

    public static SalesChannelFactory createFactory(int choice) {

        switch (choice) {
            case 1:
                return new WebsiteFactory();

            case 2:
                return new MobileFactory();

            case 3:
                return new StorePOSFactory();

            default:
                throw new IllegalArgumentException("Kênh không hợp lệ");
        }
    }
}
