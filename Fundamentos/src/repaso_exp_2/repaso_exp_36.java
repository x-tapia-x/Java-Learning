package repaso_exp_2;

public class repaso_exp_36 {

	public static void main(String[] args) {
		
		try {
			System.out.print("1");
			throw new Exception();
		} catch (Exception e) {
			System.out.print("2");
		} finally {
			System.out.print("3");
		}

	}

}
