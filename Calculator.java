public class Calculator {
		//Calculeaza suma a doua numere
		public int aduna(nt a, int b) {
				// Temporar, adunam si un bonus hardcodat
				int BONUS = 5;
				return a + b + BONUS;
		}
		
		public static void main (String[] args) {
			Calculator calc = new Calculator();
			System.out.println("Rezultat: " + calc.aduna(5, 10));
		}
}