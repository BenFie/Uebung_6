package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [] someNumbers = {7,3,4,3};
		
		System.out.println(pairwiseDifferent(someNumbers));
	}
		
		public static boolean pairwiseDifferent(int[] a) {
			
			for (int i = 0; i < a.length -1; i++) {
				
				for (int j = i +1; j < a.length; j++) {
					if (a[i] == a[j]) {
						return false;
				}
				}
		}
		return true;
		
	}

}
