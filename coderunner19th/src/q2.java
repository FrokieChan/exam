import java.util.ArrayList;

public class q2 {
	public static void main(String[] args) {
		
	}
	
	public static boolean validSolution(ArrayList<Integer> solution, int n) {
	    if (solution == null) {
	        return false;
	    }

	    if (n <= 0) {
	        return false;
	    }

	    if (solution.size() != n) {
	        return false;
	    }

	    for (int i = 0; i < solution.size(); i++) {
	        int bin = solution.get(i);

	        if (bin < 0 || bin >= n) {
	            return false;
	        }
	    }

	    return true;
	}
}
