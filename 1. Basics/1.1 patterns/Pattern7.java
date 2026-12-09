import java.util.Scanner;
public class Pattern7{
	static void pattern7(int n){
		for(int i = 0; i < n; i++){
			for(int j = 0; j < n-i-1; j++){
				System.out.print(" ");
			}
			for(int k = 0; k < 2*i+1; k++){
			System.out.print("*");
			}
			System.out.println();
			
		}
	}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		n = sc.nextInt();
		pattern7(n);
	}
}
		