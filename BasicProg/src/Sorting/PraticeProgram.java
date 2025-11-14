package Sorting;

public class PraticeProgram {

	public static void main(String[] args) {

		int a[]= {12,34,43,32,11};
		int temp=0;
		int chk=34;
		for(int i=0;i<a.length;i++) {
			if(a[i]==chk) {
				System.out.println("Element is present");
				temp++;
			}
		}
		
		if(temp==0) {
			System.out.println("Not Present");
		}

 }
	

}
