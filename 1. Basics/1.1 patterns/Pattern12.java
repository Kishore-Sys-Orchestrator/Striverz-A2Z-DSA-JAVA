import java.util.Scanner;
public class Pattern12{
	static void pattern12(int n){
		int d = (n*2)-2;
		for(int i = 0; i < n; i++){
			for(int j = 0; j < i + 1; j++){
				System.out.print(j+1);
			}
			for(int k = d; k > 0; k--){
				System.out.print(" ");
			}
			d = d-2;
			for( int l = i+1; l > 0; l--){
				System.out.print(l);
			}
			System.out.println();
		}
	}
	public static void main(String[] args){
		int n = 0;
		Scanner in = new Scanner(System.in); 
		System.out.print("Enter a number: ");
		n = in.nextInt();
		pattern12(n);
		in.close();
	}
}