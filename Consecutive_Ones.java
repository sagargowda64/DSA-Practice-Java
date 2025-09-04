package TMF;

public class Consecutive_Ones {

	public static void main(String[] args) {
		int arr[]= {1,1,0,2,1,1,1,2,3,1,1};
		
		int maxi=0;
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]==1) {
				count++;
				maxi=Math.max(maxi, count);
			}
			else {
				count=0;
			}
		}
		
		System.out.println("Maximum Consecutive_Ones are: "+maxi);
		

	}

}
