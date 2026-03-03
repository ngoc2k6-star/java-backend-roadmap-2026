import java.util.ArrayList;

void main(){
    double amountToPay = 100;
    ArrayList<Order> orderList = new ArrayList<>();
    orderList.add(new Order(1,"Nam",200));
    orderList.add(new Order(2,"Khanh",300));
    PaymentStrategy creditCard = new CreditCardPayment();
    creditCard.pay(amountToPay);
    PaymentStrategy Momo = new MomoPayment();
    Momo.pay(amountToPay);
}
