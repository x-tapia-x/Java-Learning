package repaso_exp_2;

public class repaso_exp_18 {

	public static void main(String[] args) {
		
		try {
		    System.out.print("A");
		    throw new Exception();
		} catch (Exception e) {
		    System.out.print("B");
		} finally {
		    System.out.print("C");
		}
		System.out.println("D");

	}

}
