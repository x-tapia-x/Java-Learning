package colegio;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.sql.*;

import bbdd.*;
import modelos.Alumno;
import modelos.Curso;
import modelos.Tutor;

public class Principal {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		Scanner sLeer = new Scanner(System.in);
		int opc = 0;

		BD_Colegio bd = new BD_Colegio("mysql-properties.xml");

		do {
			System.out.println("\n\nGESTIÓN COLEGIO");
			System.out.println("***************");
			System.out.println("1.Nuevo Alumno\n" + "2.Nuevo Curso\n3.Borrar Alumno\n4.Listado alumnos por curso\n"
					+ "5.Listado de cursos\n" + "6.Consultar alumno\n" + "7.Consultar tutor de un curso\n"
					+ "8.Listado alumnos por tutor\n" + "9.Listado alumnos por curso\n"
					+ "10. Alumnos con la matricula superior a un número introducido por teclado");
			System.out.print("\tTeclea opción: ");
			try {
				opc = sLeer.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("Debes introducir número 1-9");
				opc = 0;
			}
			String nombre, telefono, dni, nombreCurso, descripcion, aula;
			int matricula, filas;
			Curso c1;
			Alumno al;
			ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
			HashMap<String, ArrayList<Alumno>> alumnosPorTutor = new HashMap<String, ArrayList<Alumno>>();
			HashMap<Tutor, ArrayList<Alumno>> alumnosPorTutorC = new HashMap<Tutor, ArrayList<Alumno>>();
			Tutor tutor;
			switch (opc) {
			case 1:
				System.out.println("\n\nALTA ALUMNO");
				System.out.print("Introduce nombre completo\t");
				nombre = sLeer.nextLine();
				System.out.print("Introduce telefono\t");
				telefono = sLeer.nextLine();
				System.out.print("Introduce DNI\t");
				dni = sLeer.nextLine();
				System.out.print("Introduce número de matrícula\t");
				matricula = sLeer.nextInt();
				Vector<String> cursos;
				try {
					cursos = bd.listadoCursos();
				} catch (ErrorBaseDatos e) {
					System.out.println("Contacte con sistemas:" + e.getMessage());
					break;
				}
				if (cursos.size() == 0) {
					System.out.println("No hay cursos disponibles");
					break;
				}
				System.out.println("Lista de cursos");
				for (int i = 0; i < cursos.size(); i++)
					System.out.println(cursos.get(i));
				System.out.print("Teclea el curso\t");
				String curso = sLeer.next();
				al = new Alumno(dni, nombre, curso, matricula, telefono);
				try {
					filas = bd.añadir_Alumno(al);
					switch (filas) {
					case 1:
						System.out.println("\nAlumno añadido");
						break;
					case 0:
						System.out.println("\nNo añadido, contacte con sistemas");
						break;

					}
				} catch (ErrorBaseDatos e) {
					// TODO Auto-generated catch block
					System.out.println("Contacte con sistemas:" + e.getMessage());
				}

				break;
			case 2:
				sLeer.nextLine();
				System.out.println("\n\nALTA CURSO");
				System.out.print("Introduce curso: ");
				nombreCurso = sLeer.nextLine();
				System.out.print("Introduce descripción: ");
				descripcion = sLeer.nextLine();
				System.out.print("Introduce Aula: ");
				aula = sLeer.nextLine();
				c1 = new Curso(nombreCurso, descripcion, aula);

				try {
					filas = bd.añadir_Curso(c1);
					switch (filas) {
					case 1:
						System.out.println("\nCurso añadido");
						break;
					case 0:
						System.out.println("\nNo añadido, contacte con sistemas");
						break;

					}
				} catch (ErrorBaseDatos e) {
					// TODO Auto-generated catch block
					System.out.println("Contacte con sistemas:" + e.getMessage());
				}
				break;
			case 3:
				System.out.println("Introduce matricula: ");
				matricula = sLeer.nextInt();
				try {
					filas = bd.borrar_Alumno(matricula);
					switch (filas) {
					case 1:
						System.out.println("\nAlumno borrado");
						break;
					case 0:
						System.out.println("\nNo eliminado, contacte con sistemas");
						break;
					}
				} catch (ErrorBaseDatos e) {
					// TODO Auto-generated catch block
					System.out.println("Contacte con sistemas:" + e.getMessage());
				}
				break;
			case 4:
				cursos = null;
				try {

					cursos = bd.listadoCursos();

				} catch (ErrorBaseDatos e) {
					System.out.println("Contacte con sistemas:" + e.getMessage());
					break;
				}
				if (cursos == null) {
					System.out.println("No hay cursos disponibles");
					break;
				}
				System.out.println("Lista de cursos");
				for (int i = 0; i < cursos.size(); i++)
					System.out.println(cursos.get(i).toString());

				System.out.print("Teclea el curso del cual quieres ver los alumnos\t");
				curso = sLeer.next();
				ArrayList<Alumno> listado = null;
				try {
					listado = bd.listadoAlumnosCurso(curso);
				} catch (ErrorBaseDatos e) {
					System.out.println("Contacte con sistemas:" + e.getMessage());
					break;
				}

				System.out.println("\n\nLISTADO ALUMNOS " + curso.toUpperCase() + "\n");
				for (int i = 0; i < listado.size(); i++)
					System.out.println(listado.get(i).toString());
				break;
			case 5:
				try {
					cursos = bd.listadoCursos();
				} catch (ErrorBaseDatos e) {
					System.out.println("Contacte con sistemas:" + e.getMessage());
					break;
				}
				if (cursos == null) {
					System.out.println("No hay cursos disponibles");
					break;
				}
				System.out.println("Lista de cursos");
				for (int i = 0; i < cursos.size(); i++)
					System.out.println(cursos.get(i));
				break;
			case 6:
				sLeer.nextLine();
				try {
					System.out.print("DNI: ");
					dni = sLeer.nextLine();
					al = bd.info_Alumno(dni);
					System.out.println(al);
				} catch (ErrorBaseDatos e) {
					System.out.println("Contacte con sistemas:" + e.getMessage());
					break;
				}
				break;
			case 7:
				sLeer.nextLine();
				try {
					System.out.print("curso: ");
					curso = sLeer.nextLine();
					tutor = bd.info_TutorCurso(curso);
					System.out.println(tutor);
				} catch (ErrorBaseDatos e) {
					System.out.println("Contacte con sistemas:" + e.getMessage());
					break;
				}
				break;
			case 8:
				sLeer.nextLine();
				try {
					alumnosPorTutorC = bd.listadoAlumnosTutorClase();
					if (alumnosPorTutorC.size() == 0) {
						System.out.println("No hay turores");
					} else {
						for (Tutor t : alumnosPorTutorC.keySet()) {
							System.out.println("Turor: " + t.getNombre());
							if (alumnosPorTutorC.get(t).size() == 0) {
								System.out.println("No hay alumnos para este tutor");
							} else {
								for (Alumno alumno : alumnosPorTutorC.get(t)) {
									System.out.println(alumno);
								}
							}
							System.out.println();
						}
					}
					/*
					 * if (alumnosPorTutor.size() == 0) { System.out.println("No hay turores"); }
					 * else { for (String t : alumnosPorTutor.keySet()) {
					 * System.out.println("Turor: "+t); if (alumnosPorTutor.get(t).size() == 0) {
					 * System.out.println("No hay alumnos para este tutor"); } else { for (Alumno
					 * alumno : alumnosPorTutor.get(t)) { System.out.println(alumno); } }
					 * System.out.println(); } }
					 */
				} catch (ErrorBaseDatos e) {
					System.out.println("Contacte con sistemas:" + e.getMessage());
				}
				break;
			case 9:
				try {
					bd.listadoAlumnosPorCurso();
				} catch (ErrorBaseDatos e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			case 10:
				System.out.println("Anota matricula: ");
				matricula = sLeer.nextInt();
				try {
					listado = bd.buscarAlumPorMat(matricula);
					if (listado.size() == 0)
						System.out.println("No hay alumno con matricula mayor a " + matricula);
					else {
						for (Alumno alumno : listado) {
							System.out.println(alumno);
						}
					}
				} catch (ErrorBaseDatos e) {
					System.out.println(e);
				}

				break;
			}

		} while (opc != 11);

	}

}
