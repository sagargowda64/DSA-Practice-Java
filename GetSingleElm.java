	package TMF;
	
	public class GetSingleElm {
	
		public static void main(String[] args) {
			
			int arr[]= {2,2,7};
	
			 int xorr=0;
			 for(int i=0;i<arr.length;i++) {
				 xorr=xorr^arr[i];
			 }
	
			 System.out.println(xorr);
		}
	
	}
