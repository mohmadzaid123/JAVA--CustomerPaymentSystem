//Name : mohammad ibrahim ahmed zaid
//ID : 1221265
//lecture : 6
//lap : 11
package projectJava;
public abstract class CustomerPayment implements Comparable<CustomerPayment>
{
// properties
protected String customerName;
protected int customerId;

protected double amount;

// constructor
    public CustomerPayment(String customerName, int customerId, double amount) {
        this.customerName = customerName;
        this.customerId = customerId;
        this.amount = amount;
    }

    public CustomerPayment() {
        this(null, 0 , 0.0);
    }

// setter and getter
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    // methods
    protected abstract double calculatePayment();

    void printPaymentInfo() {
        System.out.println(toString());
}

    public String toString() {
        return
                ",customerName = " + customerName  +
                ", customerId = " + customerId +
                ", amount = " + amount +"]";
    }


    public int compareTo(CustomerPayment o) {
         if( calculatePayment() < o.calculatePayment())
             return 1;
         else if (calculatePayment() == o.calculatePayment())
             return 0;
         else
             return -1;
    }
}
