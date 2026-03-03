public class MomoPayment implements PaymentStrategy{

    @Override
    public void pay(double amount) {
        System.out.println("Dang quet ma QR de thanh toan " + amount + " qua Momo");
    }
}
