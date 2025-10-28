package pattern;

public class InvertedStar {

	public static void main(String[] args) {
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4-i+1;j++) {      //n-i+1
				System.out.print("*");
			}
			System.out.println();
		}
	}

}

/*

Output
****
***
**
*

*/