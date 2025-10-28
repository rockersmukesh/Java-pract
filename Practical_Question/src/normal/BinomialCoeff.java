package normal;

public class BinomialCoeff {
	
	public static int factorial(int num) {
		int fact=1;
		for(int i=1;i<=num;i++) {
			fact=fact*i;
		}
		return fact;
	}
	
	public static int binoCoff(int n,int r) {
		int n_fact = factorial(n);
		int r_fact = factorial(r);
		int nmr_fact = factorial(n-r);
		int binoCoeff = n_fact/(r_fact*nmr_fact);
		return binoCoeff;
	}
	

	public static void main(String[] args) {
		System.out.println(factorial(4));
		System.out.println(binoCoff(5, 2));
	}

}
