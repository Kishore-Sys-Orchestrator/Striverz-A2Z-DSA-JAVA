import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Problem4{
	
	static List<Integer> problem4(List<Integer> ls){
		List<Integer> new_ls = new ArrayList<>();
		for(int i = ls.size()-1; i >= 0; i--){
			new_ls.add(ls.get(i));
		}
		return new_ls;
	}
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		List<Integer> ls = new ArrayList<>();
		System.out.print("Enter the elements (after you entered all the elements enter any letter): ");
		
		for(; in.hasNextInt();){
			ls.add(in.nextInt());
		}
		System.out.print(problem4(ls));
	}
}