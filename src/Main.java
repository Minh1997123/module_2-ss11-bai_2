public class Main {
    public static void main(String[] args) throws Exception {
        Payment[] Payments = new Payment[3];
        Payments[0] = new CreditCardPayment(100.0);
        Payments[1] = new EWalletPayment(50.0);
        Payments[2] = new CashPayment(25.0);

       for(Payment payment : Payments){
            payment.pay();
            if(payment instanceof Refundable){
                ((Refundable) payment).Refund();
            }
        }
    }
}
