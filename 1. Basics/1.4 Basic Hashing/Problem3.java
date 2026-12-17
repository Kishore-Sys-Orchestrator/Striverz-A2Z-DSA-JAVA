//Highest occuring element in an array
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Collections;

public class Problem3{
	
	static int problem3(List<Integer> ls){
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
		int maxFreq = 0, secMaxFreq = 0;
		int maxEle = -1, secMaxEle = -1;
		
		for(Map.Entry<Integer,Integer> entry : hm.entrySet()){
			int ele = entry.getKey();
			int freq = entry.getValue();
			
			if(freq > maxFreq){
				secMaxFreq = maxFreq;
				secMaxEle = maxEle;
				
				maxFreq = freq;
				maxEle = ele;
			}
			else if(freq == maxFreq){
				maxEle = Math.min(maxEle, ele);
			}
			else if(freq > secMaxFreq){
				secMaxEle = ele;
				secMaxFreq = freq;
			}
			else if(freq == secMaxFreq){
				secMaxEle = Math.min(secMaxEle, ele);
			}
		}
		return secMaxEle;
	}
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		
		List<Integer> ls = new ArrayList<Integer>();
		System.out.print("Enter values for the array: ");
		for(; in.hasNextInt();){
			ls.add(in.nextInt());
		}
		
		int res = problem3(ls);
		System.out.print(res);
	}
}