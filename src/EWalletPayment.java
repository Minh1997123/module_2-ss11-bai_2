public class EWalletPayment extends Payment implements Refundable {

    public EWalletPayment(double amount) {
        super(amount);
    }
    
    @Override
    public void pay() {
        System.out.println("Paying with e-wallet: " + this.amount);
    }
    @Override
    public void Refund() {
        System.out.println("Refunding e-wallet payment: " + this.amount);
    }
}