import java.util.*;
class code {

	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Number:");
		int num = sc.nextInt();

		for(int i = num;i>0;i/=10) {

			int digit = i%10;
			if(digit%2==1) {

				System.out.println(digit*digit);
			} 
		}
	}
}
