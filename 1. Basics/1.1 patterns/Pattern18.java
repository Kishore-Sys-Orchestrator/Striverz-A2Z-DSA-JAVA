import java.util.Scanner;
public class Pattern18{
	static void pattern18(int n){
		for(int i = 0; i < n; i++){
			for(int j = i+1; j > 0; j--){
				System.out.print((char)((65 + n)-j));
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		n = sc.nextInt();
		pattern18(n);
	}
}
		