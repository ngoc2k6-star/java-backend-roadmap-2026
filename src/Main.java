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
        orderList.add(new Order(3,"Thanh",-100));
    } catch (InvalidPriceException e){
        System.out.println("Loi: "+e.getMessage());
    } catch (Exception e){
        System.out.println("Loi");
    } finally {
      System.out.println("Ket Thuc");
    }
}
