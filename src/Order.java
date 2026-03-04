public class Order {
        private int id;
        private  String customerName;
        private  double price;
        public static int count = 0;
        Order(int id, String customerName, double price) throws InvalidPriceException {
            this.id = id;
            this.customerName = customerName;
            setPrice(price);
            count++;
        }
        public int getId(){
            return id;
        }
        public void setId(int id){
            this.id = id;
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

}
