public class Calculator {
		//Mutat variabila Bonus pentru a devenit constanta a clasei
		private static final int BONUS=5;
	
		//Calculeaza suma a doua numere
		public int aduna(int a, int b) {
				return a + b + BONUS;
		}
		
		public static void main (String[] args) {
			Calculator calc = new Calculator();
			System.out.println("Rezultat: " + calc.aduna(5, 10));
		}
}