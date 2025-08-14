//Name : mohammad ibrahim ahmed zaid
//ID : 1221265
//lecture : 6
//lap : 11
package projectJava;
public class Check extends CustomerPayment implements Payable{
    // properties
    public static final int  CASHIER =1;
    public static final int  CERTIFIED =2;

    public static final int  PERSONAL =3;
    private int accountNumber;
    private double accountBalance;
    private int type;

    // constructor

    public Check(String customerName, int customerId, double amount,int accountNumber, double accountBalance, int type) {
       super(customerName,customerId, amount);
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.type = type;
    }
    public Check() {
       this(null,0,0.0,0,0.0,1);
    }

// setter and getter

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public int getType() {
        return type;
    }

    // methods
    public void setType(int type) {
        if(type==CASHIER || type == CERTIFIED || type==PERSONAL )
        this.type = type;
        else
            System.out.println("NOT valid");
    }

    public void deductAmountFormBalance()
    {
        if(  type== CERTIFIED ||  type== CERTIFIED )
        setAccountBalance(getAccountBalance()-getAmount());
    }

    protected double calculatePayment()
    {

        return (getAmount());
    }

    @Override
    public String toString() {
        return "Check[" +
                "accountNumber=" + accountNumber +
                ", accountBalance=" + accountBalance +
                ", type=" + type + super.toString();
    }

    void printPaymentInfo() {
        System.out.println(toString() + "payment ="+ calculatePayment());
    }

  public boolean isAuthorized()
    {


        if(  type== CASHIER ||amount<=accountBalance ){
            deductAmountFormBalance();
        return true;
        }
        else{
            return false;}
    }
}
