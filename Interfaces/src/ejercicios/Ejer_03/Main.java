package ejercicios.Ejer_03;

import java.util.Collections;
import java.util.Vector;

public class Main {

	public static void main(String[] args) {
		// ArrayList<Student> al=new ArrayList<Student>();
		Vector<Student> al = new Vector();
		al.add(new Student(101, "Luis", 23, "12/02/2004"));
		al.add(new Student(106, "Gemma", 27, "02/08/2007"));
		al.add(new Student(105, "Pedro", 21, "23/06/2004"));

		Collections.sort(al, new StudentPorNombre());
		for (Student st : al) {
			System.out.println(st);
		}
		System.out.println("Ordenado por fecha reciente a antigua: ");
		Collections.sort(al, new StudentPorFecha());
		for (Student st : al) {
			System.out.println(st);
		}
	}

}
