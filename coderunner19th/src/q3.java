import java.util.ArrayList;

public class q3 {
	public static void main(String[] args) {
		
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
}
