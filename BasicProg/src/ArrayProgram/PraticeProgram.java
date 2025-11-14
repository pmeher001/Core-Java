package ArrayProgram;
public class PraticeProgram {
	public static void main(String[] args) {

		int a[]= {12,34,54,3,45,67,3};
		
		for(int i=0;i<a.length;i++) {
			
			for(int j=i+1;j<a.length;j++) {
				if(a[i]==a[j]) {
					for(int k=i;k<a.length-1;k++) {
						a[k]=a[k+1];
					}
				}
			}
		}
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	
	}
}
