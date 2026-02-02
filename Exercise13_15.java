// Look for WRITE YOUR CODE to write your code
import java.math.*;
import java.util.Scanner;

public class Exercise13_15 {
  public static void main(String[] args) {
    // Prompt the user to enter two Rational numbers
    Scanner input = new Scanner(System.in);
    System.out.print("Enter rational r1 with numerator and denominator seperated by a space: ");
    String n1 = input.next();
    String d1 = input.next();

    System.out.print("Enter rational r2 with numerator and denominator seperated by a space: ");
    String n2 = input.next();
    String d2 = input.next();

    RationalUsingBigInteger r1 = new RationalUsingBigInteger(
      new BigInteger(n1), new BigInteger(d1));
    RationalUsingBigInteger r2 = new RationalUsingBigInteger(
      new BigInteger(n2), new BigInteger(d2));

    // Display results
    System.out.println(r1 + " + " + r2 + " = " + r1.add(r2));
    System.out.println(r1 + " - " + r2 + " = " + r1.subtract(r2));
    System.out.println(r1 + " * " + r2 + " = " + r1.multiply(r2));
    System.out.println(r1 + " / " + r2 + " = " + r1.divide(r2));
    System.out.println(r2 + " is " + r2.doubleValue());
  }
}

// Name the revised Rational class RationalUsingBigInteger
class RationalUsingBigInteger extends Number
    implements Comparable<RationalUsingBigInteger> {
  // Data fields for numerator and denominator
  private BigInteger numerator = BigInteger.ZERO;
  private BigInteger denominator = BigInteger.ONE;

  // WRITE YOUR CODE

  public RationalUsingBigInteger() {
    this(BigInteger.ZERO, BigInteger.ONE);
  }
  public RationalUsingBigInteger(BigInteger numerator, BigInteger denominator) {
    if (denominator.equals(BigInteger.ZERO)) {
      throw new ArithmeticException("Denominator cannot be zero");
    }

    if (denominator.signum() < 0) {
      numerator = numerator.negate();
      denominator = denominator.negate();
    }

    BigInteger gcd = numerator.gcd(denominator); // gcd is nonnegative
    this.numerator = numerator.divide(gcd);
    this.denominator = denominator.divide(gcd);
  }

  public BigInteger getNumerator() {
    return numerator;
  }

  public BigInteger getDenominator() {
    return denominator;
  }

  public RationalUsingBigInteger add(RationalUsingBigInteger other) {
    BigInteger n = this.numerator.multiply(other.denominator)
        .add(other.numerator.multiply(this.denominator));
    BigInteger d = this.denominator.multiply(other.denominator);
    return new RationalUsingBigInteger(n, d);
  }

  public RationalUsingBigInteger subtract(RationalUsingBigInteger other) {
    BigInteger n = this.numerator.multiply(other.denominator)
        .subtract(other.numerator.multiply(this.denominator));
    BigInteger d = this.denominator.multiply(other.denominator);
    return new RationalUsingBigInteger(n, d);
  }

  public RationalUsingBigInteger multiply(RationalUsingBigInteger other) {
    BigInteger n = this.numerator.multiply(other.numerator);
    BigInteger d = this.denominator.multiply(other.denominator);
    return new RationalUsingBigInteger(n, d);
  }

  public RationalUsingBigInteger divide(RationalUsingBigInteger other) {
    if (other.numerator.equals(BigInteger.ZERO)) {
      throw new ArithmeticException("Cannot divide by 0");
    }
    BigInteger n = this.numerator.multiply(other.denominator);
    BigInteger d = this.denominator.multiply(other.numerator);
    return new RationalUsingBigInteger(n, d);
  }

  @Override
  public String toString() {
    if (denominator.equals(BigInteger.ONE)) {
      return numerator.toString();
    }
    return numerator + "/" + denominator;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof RationalUsingBigInteger)) return false;
    RationalUsingBigInteger other = (RationalUsingBigInteger) obj;
    return numerator.equals(other.numerator) && denominator.equals(other.denominator);
  }

  @Override
  public int hashCode() {
    int result = numerator.hashCode();
    result = 31 * result + denominator.hashCode();
    return result;
  }

  @Override
  public int compareTo(RationalUsingBigInteger other) {
    BigInteger left = this.numerator.multiply(other.denominator);
    BigInteger right = other.numerator.multiply(this.denominator);
    return left.compareTo(right);
  }

  @Override
  public int intValue() {
    return (int) doubleValue();
  }

  @Override
  public long longValue() {
    return (long) doubleValue();
  }

  @Override
  public float floatValue() {
    return (float) doubleValue();
  }

  @Override
  public double doubleValue() {
    BigDecimal n = new BigDecimal(numerator);
    BigDecimal d = new BigDecimal(denominator);
    return n.divide(d, 16, RoundingMode.HALF_UP).doubleValue();
  }
}