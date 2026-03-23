package lambdaAusdrücke;

public class LambdaExpressionSupplier {

	
	public class Lamp{
		private static String name = "Latifa";
		private static int watt = 1980;
	
	
	
		public static class Bulb{
			public void output() {
				System.out.println(name);
				System.out.println(watt);
			}
		}
	}
	
	public static void main(String[] args) {
		Lamp.Bulb p = new Lamp.Bulb();
		p.output();

	}

}
