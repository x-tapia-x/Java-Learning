package bbdd;
/*
 * BD_Agenda: Operaciones de inserci�n, borrado y b�squeda en la tabla contactos
 */

import java.sql.*;
import java.util.*;

import modelos.Contacto;

public class BD_Agenda extends BD_Conector {
	private static Statement s;
	private static ResultSet reg;

	public BD_Agenda(String bbdd) {
		super(bbdd);
	}

	public boolean añadir(Contacto ct) {
		String cadena = "INSERT INTO contactos VALUES('" + ct.getNombre() + "','" + ct.getApellidos() + "','"
				+ ct.getTelefono() + "')";

		try {
			this.abrir();
			s = c.createStatement();
			s.executeUpdate(cadena);
			s.close();
			this.cerrar();
			return true;
		} catch (SQLException e) {
			this.cerrar();
			return false;
		}

	}

	public int borrar(String tel) {
		String cadena = "DELETE FROM contactos WHERE telefono='" + tel + "'";

		try {
			this.abrir();
			s = c.createStatement();
			int filas = s.executeUpdate(cadena);
			s.close();
			this.cerrar();
			return filas;

		} catch (SQLException e) {
			this.cerrar();
			return -1;
		}
	}

	public String buscarTelefono(Contacto ct) {
		String cadena = "SELECT telefono FROM contactos WHERE nombre='" + ct.getNombre() + "' AND apellidos='"
				+ ct.getApellidos() + "'";
		try {
			String t = "";
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadena);
			if (reg.next())
				t = reg.getString(1);
			// t=reg.getString("telefono");

			s.close();
			this.cerrar();
			return t;
		} catch (SQLException e) {
			return null;
		}

	}

	public String[] buscarNombreApellido(String tel) {
		String cadena = "SELECT nombre, apellidos FROM contactos WHERE telefono='" + tel + "'";
		try {
			String array[] = { "", "" };
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadena);
			if (reg.next()) {
				array[0] = reg.getString(1);
				array[1] = reg.getString(2);
			}
			// t=reg.getString("telefono");

			s.close();
			this.cerrar();
			return array;
		} catch (SQLException e) {
			return null;

		}

	}

	public String buscarTelefono2(String tel) {
		String cadena = "SELECT nombre, apellidos FROM contactos WHERE telefono='" + tel + "'";
		try {
			String datos = "";
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadena);
			if (reg.next()) {
				datos += reg.getString("nombre");
				datos += " " + reg.getString("apellidos");
			}
			// t=reg.getString("telefono");

			s.close();
			this.cerrar();
			return datos;
		} catch (SQLException e) {
			return null;
		}
	}

	public Contacto buscarTelefono3(String tel) throws SQLException {
		String cadena = "SELECT nombre, apellidos FROM contactos WHERE telefono='" + tel + "'";
		Contacto c1 = null;
		this.abrir();
		s = c.createStatement();
		reg = s.executeQuery(cadena);
		if (reg.next()) {
			c1 = new Contacto(reg.getString("nombre"), reg.getString("apellidos"), tel);
		}
		s.close();
		this.cerrar();
		return c1;
	}

	public ArrayList<Contacto> mostrarContactos() {
		ArrayList<Contacto> v = new ArrayList<Contacto>();
		String cadena = "SELECT * FROM contactos ";
		try {

			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadena);
			while (reg.next()) {
				v.add(new Contacto(reg.getString("nombre"), reg.getString("apellidos"), reg.getString("telefono")));
			}

			s.close();
			this.cerrar();
			return v;
		} catch (SQLException e) {
			return null;
		}

	}

	public int modificar(Contacto c1) {
		String cadena = "UPDATE contactos set nombre = '" + c1.getNombre() + "', apellidos = '" + c1.getApellidos()
				+ "' WHERE telefono='" + c1.getTelefono() + "'";
		try {
			this.abrir();
			s = c.createStatement();
			int filas = s.executeUpdate(cadena);
			s.close();
			this.cerrar();
			return filas;

		} catch (SQLException e) {
			this.cerrar();
			return -1;
		}
	}
}
