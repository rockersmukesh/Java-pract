package com.code.day14;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {

	public static void main(String[] args) {
		HashMap<String, Integer> contacts= new HashMap<>();
		contacts.put("Vaibhav", 2689);
		contacts.put("Shivan", 1459);
		contacts.put("Shiro", 5907);
		System.out.println("Contact book: "+contacts);
		
		contacts.put("Shivan", 7900);
		System.out.println("Contacts book: "+contacts);
		
		//foreach(lambda expression)
		System.out.println("Contact book");
		contacts.forEach((name,number)->{
			System.out.println(name +":"+number);
		});
		
		contacts.put("Pranjal", 5903);
		System.out.println("Is Shivan deleted? "+contacts.remove("Shivan",7900));
		
		System.out.println("Is pranjal deleted? "+contacts.remove("Pranjal",2978));
		System.out.println("Contact book: "+contacts);
		
		System.out.println("Deleted value is: "+contacts.remove("Vaibhav"));
		
		System.out.println("Contact book: "+contacts);
		System.out.println("Is shivan exist in my contact book? "+contacts.containsKey("Shivan"));
		System.out.println("Is 1459 exist in my contact book? "+contacts.containsKey(1459));
		
		for(Map.Entry<String,Integer> tempData:contacts.entrySet()) {
			System.out.println(tempData.getKey()+":"+tempData.getValue());
		}
	}

}
