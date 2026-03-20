
public class TestLoops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		for loop
		int a = 5;
		String [] names = {"Nathalina","John","Mudiria"};
		for(int i = 0 ; i < names.length ; i++) {
	         System.out.println("The name in the array are :" +names[i]);
		}
		for(int x = 0 ; x < a ; x++) {
			System.out.println("the next value of x is :" +x);
		}
//		while loop
		int i=0;
		while(i < names.length) {
			System.out.println("The name in the array with the while loop is: "+names[i]);
			i++;
		}
//		do while loop
			int n = 0 ;
			do {
				System.out.println("The names in the array using do while loop is :" +names[n]);
				n++;
			}while(n < names.length);
		

	}

}
