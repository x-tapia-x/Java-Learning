package Práctica_04;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		// TODO Auto-generated method stub
		int dia, mes, año;
		System.out.print("Escribe un dia: ");
		dia = sc.nextInt();
		while (dia < 1 || dia > 31) {
			System.out.print("Escribe un dia(1-31): ");
			dia = sc.nextInt();
		}

		System.out.print("Escribe un mes: ");
		mes = sc.nextInt();
		while (mes < 1 || mes > 12) {
			System.out.print("Escribe un mes(1-12): ");
			mes = sc.nextInt();
		}

		System.out.print("Escribe un año: ");
		año = sc.nextInt();

		System.out.println("Fecha: "+dia+"/"+mes+"/"+año);
		
		if (dia == 31) {
			dia=0;
			if(mes==12) {
				mes=0;
				año++;
			} else {
				mes++;	
			}
		} else {
			dia++;
		}
		
		System.out.println("Al dia siguiente: " +dia+"/"+mes+"/"+año);
		
		sc.close();
	}
}
