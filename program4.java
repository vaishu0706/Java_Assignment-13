import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		int num = row;
		int n = row;
		for(int i=1;i<=row; i++) {

			int num4 = n;
			int num2 = num;
			for(int j=1; j<=i; j++) {
				System.out.print(num2+"\t");
				num2+=n;;
			}
		System.out.println("");
		num--;
		n--;
		}
	}
}
