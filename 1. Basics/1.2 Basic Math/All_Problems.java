import java.util.Scanner;

public class All_Problems{
	
	// public static int problem1(int n){
		// int count = 0;
		// while(n > 0){
			// n = n / 10;
			// count++;
		// }
		// return count;
		
	// }
	// public static int problem2(int n){
		// int count = 0;
		// while(n > 0){
			// int t;
			// t = n % 10;
			// if( t % 2 != 0){
				// count++;
			// }
			// n = n / 10;
		// }
		// return count;
	// }
	// public static int problem3(int n){
		// int rev = 0;
		// while(n > 0){
		// rev = rev * 10 + (n % 10);
		// n = n / 10;
		// }
		// return rev;
		
	// }
	// public static boolean problem4(int n){
		// int rev = 0;
		// int t = n;
		// while(t > 0){
			// rev = rev * 10 + (t % 10);
			// t = t / 10; 
		// }
		// return (rev == n);
	// }
	// public static long problem5(int n){
		// int t = 0;
		// int l_dig = 0;
		// while(n > 0){	
		// t = n % 10;
		// if(t > l_dig)
			// l_dig = t;
		// n = n / 10;;
		// }
		// return l_dig;
	// }
	// public static int problem6(int n){
		// if(n < 0)
			// return 0;
		// if(n == 1 || n == 0)
			// return 1;
		
		// return n*problem6(n-1);
	// }
	
	
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = in.nextInt();
		// int res1 = problem1(num);
		// System.out.print(res1);
		// int res2 = problem2(num);
		
		// System.out.print(res2);
		// int res3 = problem3(num);
		// System.out.print(res3);
		// boolean res4 = problem4(num);
		// System.out.print(res4);
		// long res5 = problem5(num);
		// System.out.print(res5);
		// int res6 = problem6(num);
		// System.out.print(res6);
	}
}