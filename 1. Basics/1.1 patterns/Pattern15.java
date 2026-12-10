import java.util.Scanner;
public class Pattern15{
	static void pattern15(int n){
		for(int i = n; i >= 0; i--){
			char c = 'A';
			for(int j = i+1; j > 0; j--){
				System.out.print(c + " ");
				c++;
			}
			System.out.println();
	}}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		n = sc.nextInt();
		pattern15(n);
	}
}
		