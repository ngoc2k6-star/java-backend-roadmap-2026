import java.util.ArrayList;

void main() {
    try {
        double amountToPay = 100;
        ArrayList<Order> orderList = new ArrayList<>();
        orderList.add(new Order(1, "Nam", 200));
        orderList.add(new Order(2, "Khanh", 300));
        PaymentStrategy creditCard = new CreditCardPayment();
        creditCard.pay(amountToPay);
        PaymentStrategy Momo = new MomoPayment();
        Momo.pay(amountToPay);
        int loiLogic = 10 / 0;
        orderList.add(new Order(3,"Thanh",10/0));
    } catch (ArithmeticException e) {
        System.out.println("Loi khong the chia cho 0");
    } catch (Exception e) {
        System.out.println("Loi he thong" + e.getMessage());
    } finally {
        System.out.println("Ket thuc quy trinh");
    }
}
