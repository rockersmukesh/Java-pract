package normal;

public class PrintPrimeNumber {
	public static void main(String[] args) {
		int num=5;
		boolean isPrime = true;
		int i;
		
		for(i=2;i<num/2;i++) {
			isPrime=true;
			for(i=2;i<num;i++) {
				if(num%i==0) {
					isPrime=false;
				}
			}
			if(isPrime)
				System.out.println(i+" ");
		}
	}
}
