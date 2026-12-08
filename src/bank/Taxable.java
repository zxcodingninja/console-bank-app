package bank;

public interface Taxable {
   default double getTaxRate() {
      return 0.15;
   }
   double calculateAnnualTax();
}
