package code.day10;

public class StringExp {
	public static void main(String[] args) {
		String str1 = "Hello";
		String myStr = "Hello";
		String newStr = new String("Hello");
		System.out.println("Check str1==myStr?" + (str1 == myStr));
		System.out.println(str1);
		System.out.println("Check str1==newStr" + (str1 == newStr));

		// String Methods

		String msg = "Hii Today I am learning java";
		String msg1 = "Hii Today I am learning javascript";
		String msg2 = "Hii Today I am learning JAVA";
	System.out.println("charAt(0): "+msg.charAt(0));
	System.out.println("charAt(10): "+msg.charAt(10));
	
	System.out.println("contains: "+msg.contains("I am"));
	
	System.out.println("Equals: "+msg.equals(msg1));
	System.out.println("Equals: "+msg.equals(msg2));
	System.out.println("Equals: "+(msg==msg1));
	
	System.out.println("EqualsIgnoreCase: "+msg.equalsIgnoreCase(msg2));
	
	System.out.println("Index of: "+msg.indexOf("Today"));
	System.out.println("First Index of: "+msg.indexOf("a"));
	System.out.println("Last Index of: "+msg.lastIndexOf("i"));
	
	System.out.println("Length: "+msg.length());
	System.out.println("charAt last index position: "+msg.charAt(msg.length()-1));

		System.out.println("Before replace: " + msg);
		String replaceStr = msg.replace('a', '@');
		System.out.println("After replace:" + replaceStr);
		replaceStr = msg.replace("java", "JavaScript");
		System.out.println("After replace java to js: " + replaceStr);

		String greet = "Hello";
		String msg3 = "Good morning";
		System.out.println("Concat:" + greet.concat(" ").concat(msg3));

		String msg4 = "Today, is, a, good, day";
		String[] msgArray = msg4.split("a");
		// enhance for loop
		for (String temp : msgArray) {
			System.out.println(temp);
		}

		String name = " Abdul Gani ";
		System.out.println("Length of name: " + name + "is " + name.length());
		name = name.trim();
		System.out.println("Length of name: " + name + " is " + name.length());

		name = " ";
		System.out.println("isBlank(): " + name.isBlank());
		System.out.println("isEmpty(): " + name.isEmpty());

		name = "pranjal sharma";
		String nameSubStr = name.substring(2, 7);
		System.out.println("substr: " + nameSubStr);
		nameSubStr = name.substring(8);
		System.out.println("substr: " + nameSubStr);
	}
}
