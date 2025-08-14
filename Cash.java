//Name : mohammad ibrahim ahmed zaid
//ID : 1221265
//lecture : 6
//lap : 11
package projectJava;
public class Cash extends CustomerPayment{
  // properties
 private   double discountRate;

 // constructor
 public Cash(String customerName, int customerId, double amount ,double discountRate) {
  super(customerName,  customerId,  amount);
  this.discountRate = discountRate;
 }

 public Cash()
 {
  this(null,0,0.0,0.0);
 }

 // setter and getter
 public double getDiscountRate() {
  return discountRate;
 }

 public void setDiscountRate(double discountRate) {
  this.discountRate = discountRate;
 }

 // methods
 protected double calculatePayment()
 {
  double paymentAfterDisCount = getAmount() - getAmount()*(discountRate/100);

  return (paymentAfterDisCount);
 }


 public String toString() {
  return "Cash[" +
          "discountRate=" + discountRate + super.toString();
 }

 void printPaymentInfo() {
  System.out.println(toString() + "payment ="+ calculatePayment());
 }
}
