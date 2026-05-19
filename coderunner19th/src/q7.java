import java.util.ArrayList;
import java.util.Random;

public class q7 {

    private static Random rand = new Random();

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

    public static ArrayList<Integer> randomSolution(int n) {
        if (n <= 0) {
            return null;
        }

        ArrayList<Integer> solution = new ArrayList<Integer>();

        for (int i = 0; i < n; i++) {
            solution.add(rand.nextInt(n));
        }

        return solution;
    }

    public static ArrayList<Integer> smallChange(ArrayList<Integer> solution) {
        if (solution == null || solution.size() == 0) {
            return null;
        }

        int n = solution.size();

        if (!validSolution(solution, n)) {
            return null;
        }

        ArrayList<Integer> newSolution = new ArrayList<Integer>(solution);

        if (n == 1) {
            return newSolution;
        }

        int index = rand.nextInt(n);

        int oldBin = newSolution.get(index);
        int newBin = rand.nextInt(n);

        while (newBin == oldBin) {
            newBin = rand.nextInt(n);
        }

        newSolution.set(index, newBin);

        return newSolution;
    }

    public static double fitness(ArrayList<Double> weights, ArrayList<Integer> solution, double c) {
        if (!validWeights(weights, c)) {
            return Double.MAX_VALUE;
        }

        if (!validSolution(solution, weights.size())) {
            return Double.MAX_VALUE;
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

    public static ArrayList<Integer> solve(ArrayList<Double> weights, double c, int iter) {
        if (!validWeights(weights, c)) {
            return null;
        }

        if (iter < 1) {
            iter = 1;
        }

        int n = weights.size();

        ArrayList<Integer> current = randomSolution(n);
        ArrayList<Integer> best = new ArrayList<Integer>(current);

        double currentFitness = fitness(weights, current, c);
        double bestFitness = currentFitness;

        for (int i = 0; i < iter; i++) {
            ArrayList<Integer> candidate = smallChange(current);

            double candidateFitness = fitness(weights, candidate, c);

            if (candidateFitness <= currentFitness) {
                current = candidate;
                currentFitness = candidateFitness;
            }

            if (candidateFitness < bestFitness) {
                best = new ArrayList<Integer>(candidate);
                bestFitness = candidateFitness;
            }
        }

        return best;
    }
}
