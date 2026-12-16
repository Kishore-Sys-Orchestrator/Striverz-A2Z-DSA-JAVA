import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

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
	// public static int problem7(int n){
		// int count = 0;
		// int sum = 0;
		// int temp = n;
		// while(temp > 0){
			// count++;
			// temp = temp/10;
		// }
		// while(n > 0){
			// int t = n % 10;
			// sum += Math.pow(t,count);
			// n = n / 10;
		// }
		// return sum;
	// }
	
   /*
	public static boolean problem8(int n){
		//method 1
		
		// 1. If the given number is <= 1 then it is not a perfect number.
		// 2. 1 is divisor of all number so,Initialize sum = 1.
		// 3. loop from 2 until the given number and add ith number to sum if its divide the given number.
		
		
		//method2
		
		// 1. If the given number is <= 1 then it is not a perfect number.
		// 2. 1 is divisor of all number so,Initialize sum = 1.
		// 3. loop from 2 to sqrt(number) and add ith number to sum if its divide the given number.
		// 4. also add the n/i to sum if (i != n/i), to avoid dduplicated adding.
		
		
		//method 2
		int sum = 1;
		if(n <= 1){
			return false;
		}
		else{
			for(int i = 2; i <= (int)(Math.sqrt(n)); i++){
				if(n % i == 0) sum += i;
				if(i != n/i) sum += n/i;
			}
			
		}
		return n == sum;
	}
    */
	
	// public static boolean problem9(int n){
		// if(n <= 1) return false;
		// for(int i = 2; i <= (int)(Math.sqrt(n)); i++){
			// if(n % i == 0){
				// return false;
			// }
		// }
		// return true;
		// }
		
	// public static int problem10(int n){
		// int count = 0;
		// if(n <= 1) return count;
		// for(int i = 2; i <= n; i++){
			// if(problem9(i)){
				// count++;
			// }
		// }
		// return count;
	// }
	
	// public static int problem11(int n1, int n2){
		// int Max = Math.max(n1,n2);
		// int Min = Math.min(n1, n2);
		// while(Min > 0){
			// int rem = Max % Min;
			// Max = Min;
			// Min = rem;
		// }
		// return Max;
	// }
	
	// public static int problem12(int n1, int n2){
		// formula for LCM = |a * b| / GCD(a,b)
		// int gcd = problem11(n1, n2);
		// int lcm = Math.abs(n1*n2) / gcd;
		// return lcm;
	// }
	
	// public static List<Integer> problem13(int n){
		// List<Integer> ls = new ArrayList<Integer>(List.of(1));
		// for(int i = 2; i <= (int)(Math.sqrt(n)); i++){
			// if(n % i == 0)
			// {	ls.add(i);
				// if(i != n/i)
					// ls.add(n/i);
			// }
		// }
		// Collections.sort(ls);
		// return ls;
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
		
		// int res7 = problem7(num);
		// System.out.print(res7);
		
		// boolean res8 = problem8(num);
		// System.out.print(res8);
		
		// boolean res9 = problem9(num);
		// System.out.print(res9);
		
		// int res10 = problem10(num);
		// System.out.print(res10);
		
		// System.out.print("Enter num1: ");
		// int num1 = in.nextInt();
		// System.out.print("Enter num2: ");
		// int num2 = in.nextInt();
		// int res11 = problem11(num1, num2);;
		// System.out.print(res11);
		
		// System.out.print("Enter num1: ");
		// int num1 = in.nextInt();
		// System.out.print("Enter num2: ");
		// int num2 = in.nextInt();
		// int res12 = problem12(num1, num2);;
		// System.out.print(res12);
		
		// System.out.print(problem13(num));

		
	}
}