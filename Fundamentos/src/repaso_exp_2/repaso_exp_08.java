package repaso_exp_2;

public class repaso_exp_08 {

	public static void main(String[] args) {
		
		try {
			String s = null;
			s.length();
		} catch (NullPointerException e) {
			System.out.print("NPE");
		}

	}

}
