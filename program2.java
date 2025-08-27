import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		int num = 64+row;
		int num2 = row;
		for(int i=1;i<=row; i++) {
			int val = num2;
			for(int j=1; j<=row; j++) {
				System.out.print((char)num+""+val+++"\t");
			}
		System.out.println("");
		num2++;
		}
	}
}
