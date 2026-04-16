package exam_MontañaRusa;

import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class MontañaRusa {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);

		LinkedList<Entrada> colaEspera = new LinkedList<Entrada>();
		Entrada rusa[] = new Entrada[4];
		HashMap<String, Integer> contTipos = new HashMap<String, Integer>();

		int opt;
		boolean rusaLlena = false, enMarcha = false;
		int contMontados = 0;
		String codPromocional;
		contTipos.put("Normal", 0);
		contTipos.put("Bono", 0);
		contTipos.put("Promoción", 0);
		int contador;
		do {

			System.out.println(" ==================== MENU ==================== ");
			System.out.println("1) Añadir a la cola");
			System.out.println("2) Ordenar por Edad y luego por Altura");
			System.out.println("3) Montar en la attracción");
			System.out.println("4) Poner en marcha la atracción");
			System.out.println("5) Parar la atracción");
			System.out.println("6) Mostrar información de las personas en Cola y en la Atracción");
			System.out.println("7) Salir");
			do {
				System.out.print("Opción: ");
				opt = sc.nextInt();
			} while (opt < 1 || opt > 7);

			double altura;
			switch (opt) {
			case 1:
				Random r = new Random();
				int dia = r.nextInt(32) + 1;
				int mes = r.nextInt(13) + 1;
				int año = r.nextInt(70) + 1950;
				String fecha = String.format("%02d/%02d/%d", dia, mes, año);
				altura = (r.nextInt(14100) + 7000) / 100;
				double importe = ((r.nextInt(1000)) + 1) / 10.0;
				int tipo = r.nextInt(3) + 1;
				String tipoEntrada = "";
				codPromocional = "";
				switch (tipo) {
				case 1:
					tipoEntrada = "Normal";
					break;
				case 2:
					tipoEntrada = "Bono";
					break;
				case 3:
					tipoEntrada = "Promocional";
					break;
				}
				try {
					if (tipoEntrada.equals("Normal"))
						colaEspera.add(new Entrada(fecha, altura, tipoEntrada, importe));
					if (tipoEntrada.equals("Bono"))
						colaEspera.add(new Bono(fecha, altura, tipoEntrada, importe));
					if (tipoEntrada.equals("Promocional")) {
						int cantLetras = r.nextInt(3) + 1;
						for (int i = 0; i < cantLetras; i++) {
							char letra = (char) ('A' + r.nextInt(26));
							codPromocional += letra;
							// System.out.println("Letra: " + letra);
							// System.out.println("Cod: " + codPromocional);
						}
						int nums = r.nextInt(11) + 10;
						codPromocional += nums;
						colaEspera.add(new Promoción(fecha, altura, tipoEntrada, importe, codPromocional));
					}
					// System.out.println(colaEspera.getLast());
				} catch (DateTimeParseException e) {
					System.out.println("ERROR: Formato fecha de nacimiento incorrecto: " + fecha);
				}
				break;
			case 2:
				Collections.sort(colaEspera);
				for (Entrada entrada : colaEspera) {
					System.out.println(entrada);
				}
				break;
			case 3:
				while (colaEspera.size() != 0 && !rusaLlena) {
					try {
						// System.out.println("Cola Actual: " + colaEspera.getFirst());
						colaEspera.getFirst().montarAtracción();
						rusa[contMontados] = colaEspera.getFirst();
						contMontados++;

						if (colaEspera.getFirst() instanceof Bono) {
							contador = contTipos.get("Bono");
							contTipos.put("Bono", ++contador);
						} else {
							if (colaEspera.getFirst() instanceof Promoción) {
								contador = contTipos.get("Promoción");
								contTipos.put("Promoción", ++contador);
							} else {
								if (colaEspera.getFirst() instanceof Entrada) {
									contador = contTipos.get("Normal");
									contTipos.put("Normal", ++contador);
								}
							}
						}

					} catch (GeisonTapiaException e) {
						System.out.println(e.getMessage());
					}
					// montado o no se deberia eliminar, no?
					colaEspera.removeFirst();
					rusaLlena = contMontados == 4;
					// System.out.println(rusaLlena);
					// System.out.println("Primero: " + (colaEspera.size() != 0));
					// System.out.println("Segundo: " + !rusaLlena);
				}
				if (rusaLlena)
					System.out.println("La montaña Rusa está llena");
				else
					System.out.println("Aun faltan " + (rusa.length - contMontados) + " personas");
				break;
			case 4:
				if (rusaLlena) {
					System.out.println("Atracción puesta en marcha");
					enMarcha = true;
				} else
					System.out.println("Faltan personas!!");
				break;
			case 5:
				if (enMarcha) {
					System.out.println("Atraccion parada");
					for (int i = 0; i < rusa.length; i++) {
						if (rusa[i] instanceof Bono)
							if (((Bono) rusa[i]).tieneViajes())
								colaEspera.add(rusa[i]);
						rusa[i] = null;
					}
					contMontados = 0;
					rusaLlena = false;
				} else {
					System.out.println("No está en marcha, LOL");
				}
				break;
			case 6:
				System.out.println(" --- Personas en la atracción --- ");
				if (contMontados == 0) {
					System.out.println("Ninguna persona se ha montado");
				} else {
					for (Entrada entrada : rusa) {
						if (entrada != null)
							System.out.println(entrada);
					}
				}
				System.out.println(" --- Cola de espera --- ");
				if (colaEspera.size() > 0) {
					for (Entrada entrada : colaEspera) {
						System.out.println(entrada);
					}

				} else {
					System.out.println("No hay cola de espera");
				}
				System.out.println(" --- Cantidad de montados --- ");
				for (String tipoMap : contTipos.keySet()) {
					System.out.println(tipoMap + ": " + contTipos.get(tipoMap));
				}
				System.out.println("Total Recaudado: " + Entrada.getRecaudado());
				break;
			}
		} while (opt != 7);
		System.out.println(" = = = =  = = = = FIN DEL PROGRAMA = = = =  = = = = ");
	}
}
