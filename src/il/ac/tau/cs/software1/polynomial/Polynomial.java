package il.ac.tau.cs.software1.polynomial;
import java.util.Arrays;
/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] arrayPolynomial;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.arrayPolynomial = new double[1];
		this.arrayPolynomial[0] = 0.0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.arrayPolynomial = Arrays.copyOf(coefficients, coefficients.length);
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = arrayPolynomial.length - 1; i >= 0; i--){
			if (this.arrayPolynomial[i] != 0){
				return i; 
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n < this.arrayPolynomial.length){
			return arrayPolynomial[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if(n >= this.arrayPolynomial.length){
			this.arrayPolynomial = Arrays.copyOf(arrayPolynomial, n + 1);
		}
		this.arrayPolynomial[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int arraylength =  Math.max(this.arrayPolynomial.length, polynomial.arrayPolynomial.length);
		double[] temepPolynomialArray = new double[arraylength];

		for(int i = 0; i < arraylength; i++){
			temepPolynomialArray[i] = this.getCoefficient(i) +  polynomial.getCoefficient(i);
		}

		return new Polynomial(temepPolynomialArray);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] temepPolynomialArray = Arrays.copyOf(arrayPolynomial, arrayPolynomial.length);
		for(int i = 0; i < arrayPolynomial.length; i++){
			temepPolynomialArray[i] *= a;
		}
		return new Polynomial(temepPolynomialArray);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0.0;
		for(int i = 0; i < arrayPolynomial.length; i++){
			sum += arrayPolynomial[i] * Math.pow(x, i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if(arrayPolynomial.length == 1){
			return new Polynomial();
		}
		double[] tempArrayPolynomial = new double[arrayPolynomial.length - 1];
		for(int i = 1; i <= this.getDegree(); i++){
			tempArrayPolynomial[i - 1] = i * arrayPolynomial[i];
		}
		return new Polynomial(tempArrayPolynomial);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial derivative = this.getFirstDerivation();
		if(derivative.computePolynomial(x) == 0 && derivative.getFirstDerivation().computePolynomial(x) != 0) return true; return false;
	}
}
