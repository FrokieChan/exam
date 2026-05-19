import java.util.*;

public class q5 {
	public static ArrayList<Integer> smallChange(ArrayList<Integer> solution) {
	    if (solution == null || solution.size() == 0) {
	        return null;
	    }

	    int n = solution.size();

	    if (!validSolution(solution, n)) {
	        return null;
	    }

	    Random rand = new Random();

	    ArrayList<Integer> newSolution = new ArrayList<Integer>(solution);

	    int index = rand.nextInt(n);

	    int oldBin = newSolution.get(index);
	    int newBin = rand.nextInt(n);

	    while (newBin == oldBin && n > 1) {
	        newBin = rand.nextInt(n);
	    }

	    newSolution.set(index, newBin);

	    return newSolution;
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