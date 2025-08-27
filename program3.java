import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Row:");
		int row = sc.nextInt();

		for(int i=1;i<=row; i++) {
			
			int num = 64+row;	
			for(int j=1; j<=row; j++) {
				
				if(i%2==0) {
					System.out.print(j+"\t");

				} else {
					System.out.print((char)num--+"\t");
				}
			}
		System.out.println("");
		}
	}
}
