import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		int num = row+64;
		for(int i=1;i<=row; i++) {
	
			int num3 = num;
			int num2 = 1;
			for(int j=1; j<=row-i+1; j++) {

				if(i%2==0) {
					System.out.print((char)num3--+"\t");

				} else {
					System.out.print(num2+++"\t");
				}

			}
		System.out.println("");
		num--;
		}
	}
}
