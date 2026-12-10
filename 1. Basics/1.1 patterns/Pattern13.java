import java.util.Scanner;
public class Pattern13{
	static void pattern13(int n){
		int d = 1;
		for(int i = 0; i < n; i++){
			for(int j = 0; j < i+1; j++){
				System.out.print(d + " ");
				d = d + 1;
			}
			System.out.println();
	}}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		n = sc.nextInt();
		pattern13(n);
	}
}
		