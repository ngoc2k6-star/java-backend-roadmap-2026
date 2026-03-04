import java.util.ArrayList;

void main() {
    try {
        AppConfig.printLogo();
        System.out.println("Ti gia thue hien tai: "+AppConfig.TAX_RATE);
        double amountToPay = 100;
        ArrayList<Order> orderList = new ArrayList<>();
        orderList.add(new Order(1, "Nam", 90));
        orderList.add(new Order(2, "Khanh", 300));
        PaymentStrategy creditCard = new CreditCardPayment();
        creditCard.pay(amountToPay);
        PaymentStrategy Momo = new MomoPayment();
        Momo.pay(amountToPay);
        orderList.add(new Order(3,"Thanh",-100));
        System.out.println("Tong Don Hang: "+Order.count);
    } catch (InvalidPriceException e){
        System.out.println("Loi: "+e.getMessage());
    } catch (Exception e){
        System.out.println("Loi");
    } finally {
      System.out.println("Ket Thuc,Tong Don Hang Xu Ly: "+Order.count);
    }
}
