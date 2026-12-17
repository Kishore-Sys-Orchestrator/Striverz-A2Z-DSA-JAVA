//Check if an array is sorted or not;

/*
Logic 1:
1. Use Collections.sort to get a sorted array. 
2. Compare the original array with the sorted one. If both are equal then return true.
otherwise return false.

Logic 2:
1. Initialize i = 0, and j = 1.
2. Under a for loop ( 0 to n-2), if( i < j ) then i++ and j++.
3. otherwise return false.
4. if the loop completes perfectly then the array is sorted so return true. 
*/
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Problem3{
	
	static boolean problem3(List<Integer> ls){
		
		/*
		
		//method 1:
		List<Integer> nls = new ArrayList<Integer>(ls);
		Collections.sort(nls);
		
		return nls.equals(ls);
		
		*/
		
		
		
		/*
		
		//Method 2:
		int  i = 0;
		int j = 1;
		for(int k = 0; k < ls.size() - 2; k++){
			if( ls.get(i) < ls.get(j) ){
				i++;
				j++;
			}
			else{
				return false;
			}
		}
		return true;
		
		*/
		
		
		
		}
	
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		List<Integer> ls = new ArrayList<Integer>();
		System.out.print("Enter elements with space and at last enter any character: ");
		for(;in.hasNextInt();){
			ls.add(in.nextInt());
		}
		
		boolean res = problem3(ls);
		System.out.print(res);
		
		
	}
}