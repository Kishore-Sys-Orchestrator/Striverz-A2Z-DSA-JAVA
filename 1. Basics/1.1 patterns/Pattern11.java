import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Pattern11{
	static void pattern11(int n){
		List<Integer> al = new ArrayList<Integer>(List.of(1));
		
		
		for(int i = 0; i < n; i++){
			if(i == 0){
				String res = al.toString().replaceAll("[\\[\\],]", "");
				System.out.println(res);
			}
			else
			{
				if(al.get(0) == 1){
					al.add(0,0);
				}
				else
				{
					al.add(0,1);
				}
			String res = al.toString().replaceAll("[\\[\\],]", "");
			System.out.println(res);
			}
			
			
		}
		
	}
	public static void main(String[] args){
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		n = sc.nextInt();
		pattern11(n);
	}
}
		