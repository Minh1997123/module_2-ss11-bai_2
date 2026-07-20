public class CreditCardPayment extends Payment implements Refundable{

    public CreditCardPayment(double amount){
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paying with credit card: " + this.amount);
    }

    @Override
    public void Refund() {
        System.out.println("Refunding credit card payment: " + this.amount);
    }
    
}