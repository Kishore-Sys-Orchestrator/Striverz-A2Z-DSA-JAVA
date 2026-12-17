//Highest occuring element in an array
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Collections;

public class Problem1{
	
	static int problem1(List<Integer> ls){
		Map<Integer, Integer> hm = new HashMap<Integer, Integer>();
		for(int i = 0; i < ls.size(); i++){
		if(hm.containsKey(ls.get(i))){
			int t = hm.get(ls.get(i));
			hm.put(ls.get(i), t+1);
		}
		else{
			hm.put(ls.get(i), 1);
		}
		}
		int maxFreq = Collections.max(hm.values());
		for( int key : hm.keySet()){
			if(hm.get(key) == maxFreq){
				return key;
			}
		}
		return -1;
	}
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		
		List<Integer> ls = new ArrayList<Integer>();
		System.out.print("Enter values for the array: ");
		for(; in.hasNextInt();){
			ls.add(in.nextInt());
		}
		
		int res = problem1(ls);
		System.out.print(res + " has max occuranceres");
	}
}