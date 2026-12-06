import java.util.Locale;

/**
 * Exercise (Chapter 13: Refactoring Techniques) — cleaning up a long method.
 *
 * <p>This exercise works differently from most of the others: <strong>the code
 * below is already correct and {@code OrderSummaryTest} already passes.</strong>
 * Your job is not to make a red test go green — it is to improve the
 * <em>structure</em> of {@link #summarize(String, String[], double[])} without
 * changing what it does. When you are finished, every test in
 * {@code OrderSummaryTest} must <strong>still pass</strong>. That is the whole
 * point of refactoring: behaviour is preserved, design improves.
 *
 * <p>Refactorings applied: Extract Method (13.2), Split Loop (13.5), Slide
 * Statements (13.6), and Replace Magic Numbers with Named Constants.
 *
 * <p>Relevant reading: 13.2 Extract Method, 13.5 Split Loop, 13.6 Slide
 * Statements.
 */
public class OrderSummary {

  /** Subtotal above which the order gets a discount. */
  private static final double DISCOUNT_THRESHOLD = 200.0;

  /** Fraction of the subtotal taken off when the order qualifies (10%). */
  private static final double DISCOUNT_RATE = 0.10;

  /** Sales tax rate charged on the discounted amount (13%). */
  private static final double TAX_RATE = 0.13;

  /** Price at or above which an item counts as premium. */
  private static final double PREMIUM_PRICE = 100.0;

  /**
   * Builds a human-readable, multi-line summary of an order.
   *
   * <p>An order gets a 10% discount when its subtotal is more than $200, and tax
   * is then charged on the discounted amount. An item costing $100 or more counts
   * as a "premium" item.
   *
   * @param customer the customer's name
   * @param itemNames the name of each item, in order
   * @param itemPrices the price of each item, in the same order as {@code itemNames}
   * @return the formatted summary, with lines separated by {@code \n}
   */
  public static String summarize(String customer, String[] itemNames, double[] itemPrices) {
    double subtotal = computeSubtotal(itemPrices);
    int premiumCount = countPremiumItems(itemPrices);
    double discount = computeDiscount(subtotal);
    double taxable = subtotal - discount;
    double tax = taxable * TAX_RATE;
    double total = taxable + tax;
    return buildReport(customer, itemNames, itemPrices,
            premiumCount, subtotal, discount, tax, total);
  }

  /**
   * Adds up the prices of all items.
   *
   * @param itemPrices the price of each item
   * @return the sum of the prices
   */
  private static double computeSubtotal(double[] itemPrices) {
    double subtotal = 0.0;
    for (int i = 0; i < itemPrices.length; i++) {
      subtotal += itemPrices[i];
    }
    return subtotal;
  }

  /**
   * Counts the items whose price is at least {@link #PREMIUM_PRICE}.
   *
   * @param itemPrices the price of each item
   * @return how many items are premium
   */
  private static int countPremiumItems(double[] itemPrices) {
    int premiumCount = 0;
    for (int i = 0; i < itemPrices.length; i++) {
      if (itemPrices[i] >= PREMIUM_PRICE) {
        premiumCount++;
      }
    }
    return premiumCount;
  }

  /**
   * Returns the discount for an order with the given subtotal.
   *
   * @param subtotal the order's subtotal
   * @return the discount amount, or 0 if the order does not qualify
   */
  private static double computeDiscount(double subtotal) {
    double discount = 0.0;
    if (subtotal > DISCOUNT_THRESHOLD) {
      discount = subtotal * DISCOUNT_RATE;
    }
    return discount;
  }

  /**
   * Formats the order summary report.
   *
   * @param customer the customer's name
   * @param itemNames the name of each item
   * @param itemPrices the price of each item
   * @param premiumCount how many items are premium
   * @param subtotal the sum of the item prices
   * @param discount the discount applied
   * @param tax the tax charged
   * @param total the final total
   * @return the formatted report
   */
  private static String buildReport(String customer, String[] itemNames, double[] itemPrices,
                                    int premiumCount, double subtotal, double discount, double tax, double total) {
    StringBuilder report = new StringBuilder();
    report.append("Order summary for ").append(customer).append("\n");
    report.append("----------------------\n");
    for (int i = 0; i < itemNames.length; i++) {
      report.append(formatItemLine(itemNames[i], itemPrices[i]));
    }
    report.append(String.format(Locale.US, "Items: %d\n", itemNames.length));
    report.append(String.format(Locale.US, "Premium items: %d\n", premiumCount));
    report.append(String.format(Locale.US, "Subtotal: $%.2f\n", subtotal));
    report.append(String.format(Locale.US, "Discount: $%.2f\n", discount));
    report.append(String.format(Locale.US, "Tax: $%.2f\n", tax));
    report.append(String.format(Locale.US, "Total: $%.2f", total));
    return report.toString();
  }

  /**
   * Formats one item's line of the report.
   *
   * @param name the item's name
   * @param price the item's price
   * @return the line, ending in a newline
   */
  private static String formatItemLine(String name, double price) {
    return String.format(Locale.US, "%s: $%.2f\n", name, price);
  }
}
