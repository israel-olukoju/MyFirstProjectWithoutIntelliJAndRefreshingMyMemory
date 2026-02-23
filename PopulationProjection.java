public class PopulationProjection {
	public static void main(String[] args) {
		// Total Seconds in a year
		int amountOfSecondsInAYear = 365 * 24 * 60 * 60;
	
		int birthSec = amountOfSecondsInAYear / 7;
		int deathSec = amountOfSecondsInAYear / 13;
		int immigrantSec = amountOfSecondsInAYear / 45;

		// Total Population
		int population = 312_032_486;
		int totalPopulation = birthSec - deathSec + immigrantSec;

		// Total Population of five years
		int firstYear = population + totalPopulation;
		int secondYear = firstYear + totalPopulation;
		int thirdYear = secondYear + totalPopulation;
		int fourthYear = thirdYear + totalPopulation;
		int fifthYear = fourthYear + totalPopulation;

		// Display
		System.out.println("First Year: " + firstYear);
		System.out.println("Second Year: " + secondYear);
		System.out.println("Third Year: " + thirdYear);
		System.out.println("Fourth Year: " + fourthYear);
		System.out.println("Fifth Year: " + fifthYear);
	}
}