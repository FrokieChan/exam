import java.util.ArrayList;

public class q6 {
	public static double fitness(
		    ArrayList<Double> weights,
		    ArrayList<Integer> solution,
		    double c
		) {
		    if (!validWeights(weights, c)) {
		        return -1;
		    }

		    if (!validSolution(solution, weights.size())) {
		        return -1;
		    }

		    int n = weights.size();

		    double totalFitness = 0.0;

		    for (int bin = 0; bin < n; bin++) {
		        double binSum = 0.0;
		        boolean used = false;

		        for (int i = 0; i < n; i++) {
		            if (solution.get(i) == bin) {
		                binSum += weights.get(i);
		                used = true;
		            }
		        }

		        if (used) {
		            if (binSum <= c) {
		                totalFitness += c - binSum;
		            } else {
		                totalFitness += binSum;
		            }
		        }
		    }

		    return totalFitness;
		}
	
	public static boolean validWeights(ArrayList<Double> weights, double c) {
	    if (weights == null) {
	        return false;
	    }

	    if (weights.size() == 0) {
	        return false;
	    }

	    if (c <= 0) {
	        return false;
	    }

	    for (int i = 0; i < weights.size(); i++) {
	        double w = weights.get(i);

	        if (!checkWeight(w, c)) {
	            return false;
	        }
	    }

	    return true;
	}
	public static boolean checkWeight(double weight, double c) {
	    return weight > 0 && weight <= c;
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
