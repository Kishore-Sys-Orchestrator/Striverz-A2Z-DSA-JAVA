import java.util.Scanner;
public class Pattern6{
	static void pattern6(int n){
		for(int i = 0; i < n; i++){
			int t = 0;
			for(int j = n-i-1; j >= 0; j--){
				System.out.print(++t);
			}
			System.out.println();
	}}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		n = sc.nextInt();
		pattern6(n);
	}
}
		