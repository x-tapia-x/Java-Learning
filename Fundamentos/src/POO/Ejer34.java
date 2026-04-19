package POO;

public class Ejer34 {
	public static void main(String[] args) {
		Personaje p1 = new Personaje();
        Personaje p2 = p1;
        p2.vida = 50;
        System.out.println(p1.vida);
	}
}
