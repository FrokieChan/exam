import java.util.ArrayList;

public class lab4 {
	public static void main(String args[]) {
		
		//4.3
//		ScalesSolution s = new ScalesSolution("111111");
//		s.println();
//		s.SmallChange();
//		s.println();
		
		//4.4
//		ScalesSolution s1 = new ScalesSolution(10);
//		s1.println();
//		ScalesSolution s2 = new ScalesSolution(s1.GetSol());
//		s2.println();
//		}
		
//		ArrayList<Double> weights = new ArrayList<Double>();
//
//        weights.add(1.0);
//        weights.add(2.0);
//        weights.add(3.0);
//        weights.add(4.0);
//        weights.add(10.0);
		
		ArrayList<Double> weights = CS2604.ReadNumberFile("src/1000 Primes.txt");

        ScalesSolution best = RMHC(weights,1000, 1000);

        System.out.println("Best solution:");
        best.println();

        System.out.println("Best fitness:");
        System.out.println(best.ScalesFitness(weights));
		}
	
	public static ScalesSolution RMHC(ArrayList<Double> weights, int n, int iter) {
	    ScalesSolution sol = new ScalesSolution(n);

	    for (int i = 0; i < iter; i++) {
	        double oldFitness = sol.ScalesFitness(weights);

	        ScalesSolution oldSol = new ScalesSolution(sol.GetSol());

	        sol.SmallChange();

	        double newFitness = sol.ScalesFitness(weights);

	        if (newFitness > oldFitness) {
	            sol = oldSol;
	        }

	        System.out.println(i + " " + sol.ScalesFitness(weights));
	    }

	    return sol;
	}
}
