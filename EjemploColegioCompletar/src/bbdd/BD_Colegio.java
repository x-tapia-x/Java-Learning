package bbdd;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.time.*;
import colegio.*;
import modelos.Alumno;
import modelos.Curso;
import modelos.Tutor;

public class BD_Colegio extends BD_Conector {

	private static Statement s;
	private static ResultSet reg;

	public BD_Colegio(String file) {
		super(file);
	}

	public int añadir_Alumno(Alumno al) throws ErrorBaseDatos {
		String cadenaSQL = "INSERT INTO alumnos VALUES('" + al.getNombre() + "','" + al.getDni() + "','"
				+ al.getTelenono() + "'," + al.getMatricula() + ",'" + al.getCurso() + "','" + al.getFechaMatricula()
				+ "')";

		try {
			this.abrir();
			s = c.createStatement();
			int filas = s.executeUpdate(cadenaSQL);
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("No se puede realizar el alta");
		}
	}

	public int borrar_Alumno(int matricula) throws ErrorBaseDatos {
		String cadenaSQL = "DELETE FROM alumnos WHERE matricula=" + matricula;

		try {
			this.abrir();
			s = c.createStatement();
			int filas = s.executeUpdate(cadenaSQL);
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("No se puede borrar el alumno");
		}
	}

	public Alumno info_Alumno(int matricula) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT nombre, dni, telefono, curso, fechaMatricula FROM alumnos WHERE matricula="
				+ matricula;
		Alumno al = null;
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			if (reg.next()) {
				java.sql.Date f = reg.getDate("fechaMatricula");
				LocalDate fBuena = f.toLocalDate();
				al = new Alumno(reg.getString("dni"), reg.getString("nombre"), reg.getString("curso"), matricula,
						reg.getString("telefono"), fBuena);
				// String dni, String nombre, String curso, int matricula, String telenono,
				// LocalDate fechaMatricula
			}
			s.close();
			this.cerrar();
			return al;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("No se puede consulat el alumno");
		}
	}

	public Alumno info_Alumno(String Dni) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT nombre, matricula, telefono, curso, fechaMatricula FROM alumnos WHERE dni='" + Dni
				+ "'";
		Alumno al = null;
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			if (reg.next()) {
				java.sql.Date f = reg.getDate("fechaMatricula");
				LocalDate fBuena = f.toLocalDate();
				al = new Alumno(Dni, reg.getString("nombre"), reg.getString("curso"), reg.getInt("matricula"),
						reg.getString("telefono"), fBuena);
			}
			s.close();
			this.cerrar();
			return al;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("No se puede consulat el alumno");
		}
	}

	public int añadir_Curso(Curso curso) throws ErrorBaseDatos {
		String cadenaSQL = "INSERT INTO cursos VALUES('" + curso.getCurso() + "','" + curso.getDescripcion() + "','"
				+ curso.getAula() + "')";

		try {
			this.abrir();
			s = c.createStatement();
			int filas = s.executeUpdate(cadenaSQL);
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("No se puede realizar el alta del Curso");
		}
	}

	public ArrayList<Alumno> listadoAlumnosCurso(String curso) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT * from alumnos WHERE curso='" + curso + "'";
		ArrayList<Alumno> listaCursos = new ArrayList<Alumno>();
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				// La fecha que se extrae de la bbdd es sql.Date, hay que transformarla a
				// LocalDate
				java.sql.Date f = reg.getDate("fechaMatricula");
				LocalDate fBuena = f.toLocalDate();
				listaCursos.add(new Alumno(reg.getString("dni"), reg.getString("nombre"), reg.getString("curso"),
						reg.getInt("matricula"), reg.getString("telefono"), fBuena));

			}
			s.close();
			this.cerrar();
			return listaCursos;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("Listando alumnos curso");
		}
	}

	public Vector<String> listadoCursos() throws ErrorBaseDatos {
		String cadenaSQL = "SELECT curso from cursos";
		Vector<String> listaCursos = new Vector<String>();
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				listaCursos.add(reg.getString(1));
			}
			s.close();
			this.cerrar();
			return listaCursos;
		} catch (SQLException e) {
			// System.out.println(e.getMessage());
			throw new ErrorBaseDatos("Listando cursos");

		}
	}

	public void listadoAlumnosPorCurso() throws ErrorBaseDatos {
		String cadenaSQL = "SELECT curso from cursos";
		String curso = "";
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				curso = reg.getString(1);
				System.out.println("CURSO:" + curso);
				Statement s2 = c.createStatement();
				ResultSet reg2 = s2.executeQuery("select nombre from alumnos where curso='" + curso + "'");
				while (reg2.next()) {
					System.out.println("\t" + reg2.getString(1));
				}
				s2.close();
			}
			s.close();
			this.cerrar();
			return;
		} catch (SQLException e) {
			// System.out.println(e.getMessage());
			throw new ErrorBaseDatos("Listando cursos");

		}
	}

	public Tutor info_TutorCurso(String curso) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT dni, nombre FROM tutores t JOIN cursos c ON t.curso=c.curso WHERE c.curso='" + curso
				+ "'";
		Tutor tutor = null;
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			if (reg.next()) {
				tutor = new Tutor(reg.getString("dni"), reg.getString("nombre"), curso);
			}
			s.close();
			this.cerrar();
			return tutor;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("No se puede consulat el tutor");
		}
	}

	public HashMap<String, ArrayList<Alumno>> listadoAlumnosTutor() throws ErrorBaseDatos {
		String cadenaSQL = "SELECT * FROM tutores";
		HashMap<String, ArrayList<Alumno>> listaAlumTutor = new HashMap<String, ArrayList<Alumno>>();
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				ArrayList<Alumno> listaAlumnos = new ArrayList<Alumno>();
				String curso = reg.getString("curso");
				Statement s2 = c.createStatement();
				ResultSet reg2 = s2.executeQuery("select * from alumnos WHERE curso='" + curso + "'");
				while (reg2.next()) {
					java.sql.Date f = reg2.getDate("fechaMatricula");
					LocalDate fBuena = f.toLocalDate();
					listaAlumnos.add(new Alumno(reg2.getString("dni"), reg2.getString("nombre"),
							reg2.getString("curso"), reg2.getInt("matricula"), reg2.getString("telefono"), fBuena));
				}
				listaAlumTutor.put(reg.getString("nombre"), listaAlumnos);
				// problema si el nombre de los tutores coinciden
			}
			s.close();
			this.cerrar();
			return listaAlumTutor;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("Listando alumnos por tutor");
		}
	}

	public HashMap<Tutor, ArrayList<Alumno>> listadoAlumnosTutorClase() throws ErrorBaseDatos {
		String cadenaSQL = "SELECT * FROM tutores";
		HashMap<Tutor, ArrayList<Alumno>> listaAlumTutor = new HashMap<Tutor, ArrayList<Alumno>>();
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				ArrayList<Alumno> listaAlumnos = new ArrayList<Alumno>();
				String curso = reg.getString("curso");
				Statement s2 = c.createStatement();
				ResultSet reg2 = s2.executeQuery("select * from alumnos WHERE curso='" + curso + "'");
				while (reg2.next()) {
					java.sql.Date f = reg2.getDate("fechaMatricula");
					LocalDate fBuena = f.toLocalDate();
					listaAlumnos.add(new Alumno(reg2.getString("dni"), reg2.getString("nombre"),
							reg2.getString("curso"), reg2.getInt("matricula"), reg2.getString("telefono"), fBuena));
				}
				listaAlumTutor.put(new Tutor(reg.getString("dni"), reg.getString("nombre"), curso), listaAlumnos);
				// problema si el nombre de los tutores coinciden
			}
			s.close();
			this.cerrar();
			return listaAlumTutor;
		} catch (SQLException e) {
			System.out.println("Error BBDD: " + e.getMessage());
			throw new ErrorBaseDatos("Listando alumnos por tutor");
		}
	}

	public ArrayList<Alumno> buscarAlumPorMat(int mat) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT * from alumnos WHERE matricula >" + mat;
		ArrayList<Alumno> listaAlumnos = new ArrayList<Alumno>();
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				listaAlumnos.add(new Alumno(reg.getString("dni"), reg.getString("nombre"), reg.getString("curso"),
						reg.getInt("matricula"), reg.getString("telefono"),
						reg.getDate("fechaMatricula").toLocalDate()));
			}
			s.close();
			this.cerrar();
			return listaAlumnos;
		} catch (SQLException e) {
			throw new ErrorBaseDatos("Listando alumnos curso");
		}
	}

}
