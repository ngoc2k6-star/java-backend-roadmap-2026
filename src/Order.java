public class Order {
        private int id;
        private  String customerName;
        private  double price;
        Order(int id, String customerName, double price){
            this.id = id;
            this.customerName = customerName;
            setPrice(price);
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
        public void setPrice(double price){
            if (price > 0){
                this.price = price;
            } else {
                System.out.println("Gia Tien Khong Hop Le!");
                this.price = 0;
            }
        }

}
