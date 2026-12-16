//Sum of elements of an array.
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;


public class Problem1{
	static int problem1(List<Integer> arr){
		int sum = 0;
		for(int i = 0; i < arr.size(); i++){
			sum += arr.get(i);
		}
		return sum;
	}
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		System.out.print("Enter the elements: ");
		List<Integer> ls = new ArrayList<Integer>();
		for(; in.hasNextInt();){
			ls.add(in.nextInt());
		}			
		int res = problem1(ls);
		System.out.print(res);
	}
}