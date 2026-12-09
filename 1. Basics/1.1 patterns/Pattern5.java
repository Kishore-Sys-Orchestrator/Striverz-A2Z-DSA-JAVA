import java.util.Scanner;
public class Pattern5{
	static void pattern5(int n){
		for(int i = 0; i < n; i++){
			for(int j = n-i-1; j >= 0; j--){
				System.out.print("*");
			}
			System.out.println();
	}}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		n = sc.nextInt();
		pattern5(n);
	}
}
		