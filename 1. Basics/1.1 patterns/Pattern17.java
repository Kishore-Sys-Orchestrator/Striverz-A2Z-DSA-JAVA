import java.util.Scanner;
public class Pattern17{
	static void pattern17(int n){
		for(int i = 0; i < n; i++){
			for(int s = 0; s < n-i-1; s++){
				System.out.print(" ");
			}
			for(int j = 0; j <= i; j++){
				System.out.print((char)(65 + j));
			}
			for(int k = i - 1; k >= 0; k--){
				System.out.print((char)(65 + k));
			}
			System.out.println();
		}
		
	}
	
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		n = sc.nextInt();
		pattern17(n);
	}
}
		