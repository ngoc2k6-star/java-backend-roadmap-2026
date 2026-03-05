public class Order {
        private int id;
        private  String customerName;
        private  double price;
        public static int count = 0;
        public static int nextID = 0;
        Order(String customerName, double price) throws InvalidPriceException {
            this.customerName = customerName;
            setPrice(price);
            count++;
            nextID++;
        }
        public String getCustomerName(){
            return customerName;
        }
        public void setCustomerName(String customerName){
            this.customerName = customerName;
        }
        public double getPrice(){
            return price;
        }
        public void setPrice(double price) throws InvalidPriceException{
            if(price < 0){
                throw new InvalidPriceException("Loi Nghiep Vu: Gia tien: "+price+" Khong Hop Le");
            }
            this.price = price;
        }
        public double calculateTotal(){
            double totalPrice = price + (price*AppConfig.TAX_RATE) + AppConfig.SHIPPING_FEE;
            return totalPrice;
        }
}
