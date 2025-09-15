package TMF;

import java.util.ArrayList;

//Common elements from both arrays
public class IntersectionOfSortedarry {

	public static void main(String[] args) {
		
		int a1[]= {1,1,2,2,4,5,6,6};
		int a2[]= {1,2,2,6,7};
		
		ArrayList<Integer> inter=new ArrayList<Integer>();
		
		int i=0; int j=0;
		while(i<a1.length && j<a2.length) {
			if(a1[i]<a2[j]) {
				i++;
			}
			else if(a2[j]<a1[i]) {
				j++;
			}
			else {
				if(inter.isEmpty() || inter.get(inter.size()-1)!=a1[i]) {
					inter.add(a1[i]);
				}
				i++;
				j++;
			}
			
		}
		System.out.println(inter);
		
	}
}
