import java.util.*;

public class q4 {
	public static void main(String[] args) {
		
		System.out.println(randomSolution(3));
	}
	
	public static ArrayList<Integer> randomSolution(int n) {
	    if (n <= 0) {
	        return null;
	    }
	
	    Random rand = new Random();
	    ArrayList<Integer> solution = new ArrayList<Integer>();
	
	    for (int i = 0; i < n; i++) {
	        solution.add(rand.nextInt(n));
	    }
	
	    return solution;
	}
}
