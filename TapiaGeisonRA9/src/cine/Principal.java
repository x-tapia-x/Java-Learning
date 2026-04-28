package cine;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

import java.sql.*;

import bbdd.*;
import modelos.*;

public class Principal {

	/**
	 * autor: Geison Tapia
	 * 
	 * @param args
	 */
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		Random r = new Random();
		BD_Cine bd = new BD_Cine("mysql-properties.xml");

		int opc = 0;

		int opt, pos, filas;
		boolean incorrecto = true;
		int numSala, entradas, telefono, precio;
		try {
			ArrayList<Sala> listaSalas = bd.listaSalas();
			for (Sala sala : listaSalas) {
				System.out.println(sala);
			}
			do {
				System.out.print("Anota una sala: ");
				numSala = sc.nextInt();
				pos = buscarSala(listaSalas, numSala);
				if (pos == -1) {
					System.out.println("Sala incorrecta");
				} else {
					incorrecto = false;
					System.out.print("Entradas: ");
					entradas = sc.nextInt();
					if (entradas == 0) {
						System.out.println("No se puede reservar 0 entradas");
						System.exit(0);
					}
					if (listaSalas.get(pos).getPlazasDisponibles() >= entradas) {
						System.out.print("Telefono: ");
						telefono = sc.nextInt();
						precio = 10;
						Reserva reserva = new Reserva(precio, entradas, numSala, telefono);
						filas = bd.altaReserva(reserva);
						switch (filas) {
						case 0:
							System.out.println("No se hecho la reserva");
							break;
						case 1:
							filas = bd.modificarPlazasEnSala(entradas, numSala);
							switch (filas) {
							case 0:
								System.out.println("No se han modificado las plazas en la sala " + numSala);
								break;
							case 1:
								System.out.println("Se ha hecho la reserva con exito");
								break;
							}
							break;
						}
					} else {
						System.out.println("No hay entradas disponibles");
					}
				}
			} while (incorrecto);
		} catch (ErrorBaseDatos e) {
			System.out.println("Error, contactar con sistemas: " + e.getMessage());
		}
	}

	public static int buscarSala(ArrayList<Sala> AL, int numSala) {
		int i;
		for (i = 0; i < AL.size(); i++) {
			if (AL.get(i).getSala() == numSala) {
				return i;
			}
		}
		return -1;
	}
}
