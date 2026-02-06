public class calculator{
		
		public int add(int a ,int b ){
		return a + b;
		}
		
		public int multiply(int a , int b){
		return a * b;
		}
		
		public int square(int a){
		return a * a;
		}
		
		
		public static void main (String [] args){
			calculator calc = new calculator();
			
			
			int p1 = calc.multiply(3, 4);
			int p2 = calc.multiply(5, 7);
			int p3 = calc.add(p1, p2);
			int ans1 = calc.square(p3);
			
			int n1 = calc.add(4,7);
			int n2 = calc.add(8,3);
			int n3 = calc.square(n1);
			int n4 = calc.square(n2);
			int ans2 = calc.add(n3, n4); 
			 
			 System.out.print("\n(3 * 4 + 5 * 7)\u00B2 = " + ans1+ "\n\n");
			 
			 System.out.print("(4 + 7)\u00B2 + (8 + 3)\u00B2 = "+ ans2+ "\n");
			
			
		
		
	}
}