import java.util.Scanner;
public class Pattern4{
	static void pattern4(int n){
		for(int i = 0; i < n; i++){
			for(int j = 0; j < i+1; j++){
				System.out.print(i+1);
			}
			System.out.println();
	}}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		n = sc.nextInt();
		pattern4(n);
	}
}
		