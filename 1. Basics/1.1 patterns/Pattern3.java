import java.util.Scanner;
public class Pattern3{
	static void pattern3(int n){
		for(int i = 0; i < n; i++){
			for(int j = 0; j < i+1; j++){
				System.out.print(j+1);
			}
			System.out.println();
	}}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		n = sc.nextInt();
		pattern3(n);
	}
}
		