package ejercicios.Ejer_02;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList<Caducable> listaCaducables = new ArrayList<Caducable>();
		listaCaducables.add(new Carnet("1111F", "15/04/2025"));
		listaCaducables.add(new Medicamento("Paracetamol", "21/06/2023"));
		listaCaducables.add(new Carnet("2222H", "15/04/2026"));
		listaCaducables.add(new Medicamento("Amoxicilina", "24/09/2030"));
		listaCaducables.add(new Carnet("3333J", "15/04/2027"));
		for (Caducable caducable : listaCaducables) {
			if (caducable instanceof Carnet)
				System.out.println("DNI: " + ((Carnet) caducable).getDNI());
			if (caducable instanceof Medicamento)
				System.out.println("Medicamento: " + ((Medicamento) caducable).getNombre());
			if (caducable.caducado()) {
				System.out.println("Caducado");
			} else {
				System.out.println("Dias para caducar: " + caducable.diasCaducar());
			}
		}
	}

}
