package ejercicios.Ejer_03;

import java.util.Comparator;

public class StudentPorFecha implements Comparator<Student> {

	@Override
	public int compare(Student arg0, Student arg1) {
		if (arg0.getFecha().isAfter(arg1.getFecha())) {
			return 1;
		}
		if (arg0.getFecha().isEqual(arg1.getFecha()))
			return 0;
		return -1;
	}

}
