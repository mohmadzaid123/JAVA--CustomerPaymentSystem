
//Name : mohammad ibrahim ahmed zaid
//ID : 1221265
//lecture : 6
//lap : 11
package projectJava;
import java.util.Date;

public class CreditCard extends CustomerPayment implements Payable {
    // properties
    private double chargingFree;
    private Date expiryDate;

    // constructor
    public CreditCard(String customerName, int customerId, double amount ,double chargingFree, Date expiryDate) {
        super(customerName,customerId,amount);
        this.chargingFree = chargingFree;
        this.expiryDate = expiryDate;
    }

    // setter and getter
    public CreditCard() {
        this(null, 0, 0.0, 0.0, null);
    }
    public double getChargingFree() {
        return chargingFree;
    }

    public void setChargingFree(double chargingFree) {
        this.chargingFree = chargingFree;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    // methods
    protected double calculatePayment()
    {
        double paymentAfterFee = getAmount() +chargingFree;

        return (paymentAfterFee);
    }


    public String toString() {
        return "CreditCard[" +
                "chargingFree=" + chargingFree +
                ", expiryDate=" + expiryDate + super.toString();
    }

    void printPaymentInfo() {
        System.out.println( toString() + "payment ="+ calculatePayment());
    }

    public boolean isAuthorized()
    {
        if(expiryDate.compareTo(new Date()) >=0 )
            return true;
        else
            return false;
    }
}
