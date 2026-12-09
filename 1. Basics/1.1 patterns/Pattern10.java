import java.util.Scanner;
public class Pattern10{
	static void pattern10(int n){
		for(int i = 0; i < n; i++){
			for(int j = 0; j < i+1; j++){
				System.out.print("*");
			}
			System.out.println();
		}
		
		for(int i = n-2; i >= 0; i--){
			for(int j = 0; j < i+1; j++){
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
		pattern10(n);
	}
}
		