package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[1];
	}
	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		int n= coefficients.length;
		double[] arr = new double[n];
		for (int i=0; i<n; i++) {
			arr[i] = coefficients[i];
		}
		this.coefficients = arr;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int n = this.coefficients.length;
		for (int i = n-1; i>0 && this.coefficients[i]==0.0; i--) {
			n--;
		}
		return n-1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		int l = this.coefficients.length;
		if (n >=l){
			return 0.0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		int l = this.coefficients.length;
		if (n >= l) {
			double[] newarr = new double[n + 1];
			for (int i =0; i < l; i++) {
				newarr[i] = this.coefficients[i];
			}
			newarr[n] = c;
			this.coefficients = newarr;
		}
		else {
			this.coefficients[n] = c;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int l1 = polynomial.coefficients.length;
		int l2 = this.coefficients.length;
		int maxLen = Math.max(l1, l2);
		double[] ans = new double[maxLen];
		for (int i = 0; i < Math.min(l1, l2);i++) {
			ans[i] = polynomial.coefficients[i] + this.coefficients[i];
		}
		if (l1 != l2) {
			double[] x;
			if (l1 > l2) {x = polynomial.coefficients;}
		else {x = this.coefficients;}
			for (int i = Math.min(l1, l2); i < x.length; i++){
			ans[i] = x[i];
		}
		}
		Polynomial res = new Polynomial(ans);
		return res;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		int l = this.coefficients.length;
		double[] x = new double[l];
		for (int i = 0; i < l; i++) {
			x[i] = this.coefficients[i]*a;
		}
		Polynomial ans = new Polynomial(x);
		return ans;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double ans =0.0;
		for (int i = 0; i < this.coefficients.length; i++) {
			ans += this.coefficients[i] * Math.pow(x, i);
		}
		return ans;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int l = this.coefficients.length;
		Polynomial ans;
		if (l <= 1)  {
			ans =  new Polynomial();
		}
		else {
			double[] der = new double[l-1];
			for (int i= 0; i < l-1 ; i++) {
				der[i] = (i+1) * this.coefficients[i+1];
			}
			ans = new Polynomial(der);
	}
		return ans;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = this.getFirstDerivation();
		Polynomial second = first.getFirstDerivation();
		return first.computePolynomial(x) == 0 && second.computePolynomial(x) !=0;
	}
}