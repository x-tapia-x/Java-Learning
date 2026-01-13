package Práctica_06_Voluntario;

import java.util.Locale;
import java.util.Scanner;

public class P6V_Ejer_03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double precio, dineroRecibido, devolver;
		int b50, b20, b10, b5, euro2, euro1, cents50, cents20, cents10, cents5, cents2, cents1;

		System.out.print("Indica el precio del producto: ");
		precio = sc.nextDouble();

		System.out.print("Indica el dinero recibido del cliente: ");
		dineroRecibido = sc.nextDouble();

		devolver = precio - dineroRecibido;

		System.out.println("Dinero a devolver: " + devolver);

		b50 = (int) (devolver / 50);
		b20 = (int) (devolver % 50) / 20;
		b10 = (int) ((devolver % 50) % 20) / 10;
		b5 = (int) (((devolver % 50) % 20) % 10) / 5;
		euro2 = (int) ((((devolver % 50) % 20) % 10) % 5) / 2;
		euro1 = (int) ((((((devolver % 50) % 20) % 10) % 5) % 2) / 1);
		cents50 = (int) (((((((devolver % 50) % 20) % 10) % 5) % 2) % 1) / 0.5);
		cents20 = (int) ((((((((devolver % 50) % 20) % 10) % 5) % 2) % 1) % 0.5) / 0.2);
		cents10 = (int) (((((((((devolver % 50) % 20) % 10) % 5) % 2) % 1) % 0.5) % 0.2) / 0.1);
		cents5 = (int) ((((((((((devolver % 50) % 20) % 10) % 5) % 2) % 1) % 0.5) % 0.2) % 0.1) / 0.05);
		cents2 = (int) (((((((((((devolver % 50) % 20) % 10) % 5) % 2) % 1) % 0.5) % 0.2) % 0.1) % 0.05) / 0.02);
		cents1 = (int) ((((((((((((devolver % 50) % 20) % 10) % 5) % 2) % 1) % 0.5) % 0.2) % 0.1) % 0.05) % 0.02)
				/ 0.01);
		if (b50 > 0) {
			System.out.println("Billetes de 50€: " + b50);
		}
		if (b20 > 0) {
			System.out.println("Billetes de 20€: " + b20);
		}
		if (b10 > 0) {
			System.out.println("Billetes de 10€: " + b10);
		}
		if (b5 > 0) {
			System.out.println("Billetes de 5€: " + b5);
		}
		if (euro2 > 0) {
			System.out.println("Monedas de 2€: " + euro2);
		}
		if (euro1 > 0) {
			System.out.println("Monedas de 1€: " + euro1);
		}
		if (cents50 > 0) {
			System.out.println("Centimos de 0.50€: " + cents50);
		}
		if (cents20 > 0) {
			System.out.println("Centimos de 0.20€: " + cents20);
		}
		if (cents10 > 0) {
			System.out.println("Centimos de 0.10€: " + cents10);
		}
		if (cents5 > 0) {
			System.out.println("Centimos de 0.05€: " + cents5);
		}
		if (cents2 > 0) {
			System.out.println("Centimos de 0.02€: " + cents2);
		}
		if (cents1 > 0) {
			System.out.println("Centimos de 0.01€: " + cents1);
		}
		sc.close();
	}
}
