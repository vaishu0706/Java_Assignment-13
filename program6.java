import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		for(int i=1;i<=row; i++) {

			int num4 = row;
			int num2 = 96+row;
			for(int j=1; j<=i; j++) {

				if(i%2==0) {
					System.out.print(num4--+"\t");
				
				} else {
					System.out.print((char)num2--+"\t");
				}
			}
		System.out.println("");
		}
	}
}
