import java.util.ArrayList;

public class lab3 {
	public static void main(String args[])
	{
		ScalesSolution s = new ScalesSolution("1010x");
		ArrayList<Double> weights = CS2604.ReadNumberFile("src/1000 Primes.txt");

	
		s.println();
		System.out.println(s.ScalesFitness(weights));
	
	
	}
}
