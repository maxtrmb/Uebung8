package p2;

public class P2_main {

	public static void main(String[] args) {
		
		System.out.println(shortenToLowerCase("BruTtoSoZialProdUkt",13));
		
		}

		static public String shortenToLowerCase(String input, int shortenBy) {
			
			if(shortenBy>=input.length()) {
				
				return "";
				
			}
			
				String shortend=input.substring(0,input.length()-shortenBy);
				
				return shortend.toLowerCase();
				
		// TODO Auto-generated method stub

	}

}
