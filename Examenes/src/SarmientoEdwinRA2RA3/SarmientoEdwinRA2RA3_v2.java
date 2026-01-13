package SarmientoEdwinRA2RA3;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SarmientoEdwinRA2RA3_v2 {
	static Scanner sc = new Scanner(System.in);
	// con esto se puede usar el scanner en las funciones, solo cuando son
	// funciones unicas para pedir y que el dato se ingrese bien

	public static void main(String[] args) {
		int contador = 0, num_emple;
		long horatrabajadas = 0, minutostrabajados = 0;
		String codigoemple;
		boolean validarcod = false, formatohora = false;
		// String horasentrada, horasalida;
		LocalTime horae = null, horasa = null;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("HH:mm");
		// Scanner sc = new Scanner(System.in);
		do {
			System.out.println("Introduce tu codigo de empleado: ");
			codigoemple = sc.nextLine();
			codigoemple = codigoemple.toUpperCase();
			// ya que sabemos que da igual si es mayuscula o minuscula podemos convertilo a
			// mayusculas y trabajar con ellos, para luego no estar especificando que debe
			// ignorar si es mayus o minus
			try {
				String numcorrecto = codigoemple.substring(3, codigoemple.length());
				// no sé excatamente que quisiste hacer aquí pero ese no es el error que aplica,
				// si quieres comprobar que esos sean números seria
				num_emple = Integer.parseInt(numcorrecto);
				// eso lanzaria el error que si el número tiene un caracter y no digitos y
				// lanzaria la excepcion NumberFormatException e

				// luego para que ese número esté entre 100 y 500
				if (num_emple >= 100 && num_emple <= 500) {
					// es aquí donde debes poner el validarcod, SOLO SI LO ANTERIOR FUNCIONA, si lo
					// pones después del catch eso se ejecuta siempre
					validarcod = validarcodigo(codigoemple);
					// ahora el problema está que la variable validarcod no está inicializada, en la
					// linea donde la declaras le ponemos false
				}
			} catch (InputMismatchException e) {
				// esta excepción nunca se produce, no la tienes que controlar
				System.out.println("Número incorrecto");
				System.out.println("error: " + e.getMessage());
			} catch (NumberFormatException e) {
				System.out.println("Error en el número de empleado");
			}

			// en lugar de perder el tiempo en crear una variable para poner lo que retorne
			// la funcion que sabemos que es booleana y puede retornar true o false, lo
			// podrías poner directamente en el while así:
			// while (!validarcodigo(codigoemple))

			// está bien pero así te ahorras el crear una variable jaja
			// validarcod = validarcodigo(codigoemple);
			// lo comento porque no es aquí donde debe estar
		} while (!validarcod);

		for (int i = 1; i <= 5; i++) {

			// @formatter:off
			/*
			do {
				System.out.println("Introduce tu hora de entrada en el dia " + i);
				horasentrada = sc.nextLine();
				System.out.println("Introduce tu hora de salida en el dia " + i);
				horasalida = sc.nextLine();

				try {
					horae = LocalTime.parse(horasentrada, patron);
					horasa = LocalTime.parse(horasalida, patron);
					formatohora = true;
					// está masomenos bien pero el error es que trates a ambos en el mismo try por
					// así decirlo y que si uno de los dos no funciona dar el error
					// Debes tratarlos por separado, para esto es mejor hacerlo con una funcion
					// para pedir hora
				} catch (DateTimeParseException e) {
					System.out.println("Formato de hora incorrecta");
				}
			} while (horasa.isBefore(horae) || formatohora == false);
			*/
			// @formatter:on

			System.out.println("------ Dia " + i + " ------");
			horae = pedirHora("Hora entrada(HH:ss): ");
			// con esa funcion pedimos y validamos la hora de entrada y salida por separado.
			do {
				horasa = pedirHora("Hora salida(HH:ss): ");
				if (horasa.isBefore(horae)) {
					System.out.println("La hora de salida no puede ser antes que la de entrada");
				}
				// volvemos a pedir la hora si la hora de salida está antes que la de entrada
			} while (horasa.isBefore(horae));

			// LO DE CALCULAR LAS HORAS TRABAJADAS DEBES PONERLO AQUÍ
			// Para que lo haga por cada dia, si lo pones fuera del bucle obviamente lo va a
			// ser con el último día
			try {
				// horatrabajadas = calculaHoras(horae, horasa, codigoemple); // esto es tuyo no
				// usas el acumulador +=
				horatrabajadas += calculaHoras(horae, horasa, codigoemple);
				minutostrabajados += calculaMinutos(horae, horasa);
				// System.out.println(horatrabajadas);
			} catch (EdwinException e) {
				// TODO Auto-generated catch block
				System.out.println("Incidencia: " + e.getMessage());
				// te faltado contabilizar las 6 horas solo cuando pasa el error;
				horatrabajadas += 6;
				contador++;
			}

			// System.out.println(minutostrabajados);
			// me parece que tenemos que controlar que los minutos no sobrepasen los 60
			// minutos ya que eso sería una hora, en todo caso sería 1 hora más

		}

		if (minutostrabajados >= 60) {
			horatrabajadas += minutostrabajados / 60;
			minutostrabajados = minutostrabajados % 60;
			// esto se me acaba de ocurrir ahora, así que si Begoña pedía eso
			// explicitamente, ya tengo unas decimas menos jaja
		}
		System.out.println(
				"Has trabajado un total de : " + horatrabajadas + " horas" + " y " + minutostrabajados + " minutos");
		System.out.println("Has cumplido un total de : " + contador + " incidencias");
	}

	public static boolean validarcodigo(String codigoemple) {

		// @formatter:off
		/*
		assert (codigoemple.substring(0, 2).equalsIgnoreCase("MKT")
				|| codigoemple.substring(0, 2).equalsIgnoreCase("DES")
				|| codigoemple.substring(0, 2).equalsIgnoreCase("RRH")) : "Error en el departamento";
				
		if (codigoemple.length() == 6 || codigoemple.length() == 7)
			return true;
		String r = codigoemple.substring(0, 2); // aquí recién se te ocurre guardarlo en una variable jaja
		String regex = "^(mkt||des||rrh)[a-zA-Z]";
		if (r.matches(regex))
			return true;
		String p = codigoemple.substring(4, 6);
		String regex2 = "^[0-9]{100,500}$";
		if (codigoemple.charAt(3) == 0 && p.matches(regex2))
			return true;
		String e = codigoemple.substring(3, 5);
		String regex3 = "^[0-9]{100,500}$";
		if (e.matches(regex3))
			return true;
		 */
		// @formatter:on
		// lo anterior está bien pero es mucho mejor visualmente hacerlo así:
		String depart = codigoemple.substring(0, 3);
		assert depart.equalsIgnoreCase("MKT") || depart.equalsIgnoreCase("DES") || depart.equalsIgnoreCase("RRH")
				: "Error en el departamento";

		// todo lo del regex se puede hacer en uno solo

		String regex = "^(MKT|DES|RRH)0?[1-5][0-9]{2}$";
		// En la parte de [1-5][0-9]{2} puede parecer que está bien pero en realidad
		// valida que sea desde 100 hasta 599 por lo que no sirve del todo, para eso
		// está el if antes de ingresar en la función
		// puedes dejarlo así "^(MKT|DES|RRH)0?[0-9]{3}$" o así
		// "^(MKT|DES|RRH)[0-9]{3,4}$"
		// como te digo el if de afuera ya valida lo de los números 100-500
		if (!codigoemple.matches(regex)) {
			return false;
		}
		return true;
	}

	public static LocalTime pedirHora(String mensaje) {
		// funcion que he añadido yo
		// Sirve para pedir una hora globalmente, es decir sirve para pedir cualquier
		// hora y le puedes poner el mensaje que quieres que se muestre al pedir la
		// hora, luego si lo ajustas un poco podrias hasta tmbn especificarle desde los
		// parametros el patron que debe usar la hora
		LocalTime hora = null;
		String horaS;
		boolean correcto = false;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("HH:mm");
		do {
			System.out.print(mensaje);
			horaS = sc.nextLine();
			try {
				hora = LocalTime.parse(horaS, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Hora incorrecta");
			}
		} while (!correcto);
		return hora;
	}

	public static long calculaHoras(LocalTime horae, LocalTime horasa, String codigoemple) throws EdwinException {
		long horastrabajadas = ChronoUnit.HOURS.between(horae, horasa);
		// @formatter:off
		/*
		if ((codigoemple.substring(0, 3).equalsIgnoreCase("MKT") && horae.isAfter(LocalTime.of(10, 0))
				|| horasa.isBefore(LocalTime.of(18, 0)))
				|| (codigoemple.substring(0, 3).equalsIgnoreCase("DES") && horae.isAfter(LocalTime.of(8, 30))
						|| horasa.isBefore(LocalTime.of(16, 0)))
				|| (codigoemple.substring(0, 3).equalsIgnoreCase("RRH") && horae.isAfter(LocalTime.of(9, 0))
						|| horasa.isBefore(LocalTime.of(16, 30))))
			throw new EdwinException("SOLO 6 horas");
		*/
		// no sé cómo puedes controlar tremendo if jaja
		// tu error a sido usar isBefore para ambos, era isAfter para que entre DESPUÉS
		// de la hora de entrada, y no salga ANTES de la hora de salida
		// se segundo error es que no tiene que cumplirse que entre tarde y que salga
		// antes, si se cumple una de las dos se lanza la excepción, es decir OR --> ||
		// (codigoemple.substring(0, 3).equalsIgnoreCase("MKT") &&
		// horae.isAfter(LocalTime.of(10, 0)) || horasa.isBefore(LocalTime.of(18, 0)))
		// ANTES TENIAS ESO CON UNA &&
		// @formatter:on

		// te dejo esta forma que aunque ocupe más lineas no está muy sobrecargado y
		// creo que se entiende mejor
		String depart = codigoemple.substring(0, 3);
		LocalTime entrada;
		LocalTime salida;
		if (depart.equalsIgnoreCase("MKT")) {
			entrada = LocalTime.of(10, 00);
			salida = LocalTime.of(18, 00);
		} else {
			if (depart.equalsIgnoreCase("DES")) {
				entrada = LocalTime.of(8, 30);
				salida = LocalTime.of(16, 00);
			} else {
				entrada = LocalTime.of(9, 00);
				salida = LocalTime.of(16, 30);
			}
		}

		if (horae.isAfter(entrada)) {
			throw new EdwinException("Entra muy Tarde");
		}
		if (horasa.isBefore(salida)) {
			throw new EdwinException("Sale muy temprano");
		}
		return horastrabajadas;
	}

	public static long calculaMinutos(LocalTime horae, LocalTime horasa) {
		long minutostrabajados = ChronoUnit.MINUTES.between(horae, horasa);
		long horastrabajados = ChronoUnit.HOURS.between(horae, horasa);
		// tienes que controlar en el cado de que las horas sean 0 y aqu ese produciria
		// 7/0, lo cual da un ArithmeticException
		try {
			return minutostrabajados % (horastrabajados * 60);
		} catch (ArithmeticException e) {
			return minutostrabajados;
			// si se produce la excepción quiere decir que horas son 0, por lo que lo
			// minutos son los que son sin tener que sacar el modulo con horas
		}
	}
}
