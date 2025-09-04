package TMF;

import java.util.HashMap;

public class FirstNonRepeatingELm {

	public static void main(String[] args) {
		int[] arr= {1,2,1,4,2,4,9,9};
		
		HashMap<Integer,Integer> freq=new HashMap<Integer, Integer>();
		
		for(int elm:arr) {
			freq.put(elm, freq.getOrDefault(elm, 0)+1);
		}
		
		for(int elm:arr) {
			if(freq.get(elm)==1) {
				System.out.println(elm);
				return;
			}
		}
		
		System.out.println("No Non Repeating Elm");
	}
	
}
