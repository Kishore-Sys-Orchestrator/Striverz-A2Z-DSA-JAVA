//Count of odd numbers in an array

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class Problem2{
	static int problem2(List<Integer> ls){
		int count = 0;
		for(int i = 0; i < ls.size(); i++){
			if(ls.get(i) % 2 != 0){
				count++;
			}
		}
		return count;
		
	}
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		List<Integer> ls = new ArrayList<>();
		System.out.print("Enter the elements (after you entered all the elements enter any letter): ");
		
		for(; in.hasNextInt();){
			ls.add(in.nextInt());
		}
		int res = problem2(ls);
		System.out.print(res);
	}
}
