import java.util.Scanner;
public class Pattern16{
	static void pattern16(int n){
		char c = 'A';
		for(int i = 0; i < n; i++){
			for(int j = 0; j < i+1; j++){
				System.out.print(c + " ");
			}
			c++;
			System.out.println();
	}
	}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		n = sc.nextInt();
		pattern16(n);
	}
}
		