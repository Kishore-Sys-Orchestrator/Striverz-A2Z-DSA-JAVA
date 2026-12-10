import java.util.Scanner;
public class Pattern14{
	static void pattern14(int n){
		for(int i = 0; i < n; i++){
			char c = 'A';
			for(int j = 0; j < i+1; j++){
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
		pattern14(n);
	}
}
		