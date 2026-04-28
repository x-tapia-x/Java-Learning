package bbdd;

import java.sql.*;
import java.util.*;

import cine.ErrorBaseDatos;
import modelos.*;

import java.time.*;

public class BD_Cine extends BD_Conector {

	private static Statement s;
	private static ResultSet reg;

	public BD_Cine(String file) {
		super(file);
	}

	public ArrayList<Sala> listaSalas() throws ErrorBaseDatos {
		ArrayList<Sala> listaSalas = new ArrayList<Sala>();
		String cadenaSQL = "SELECT * FROM salas ";
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				listaSalas.add(new Sala(reg.getString("pelicula"), reg.getInt("aforo"), reg.getInt("sala"),
						reg.getInt("plazas_ocupadas"), reg.getInt("aforo") - reg.getInt("plazas_ocupadas")));
			}
			s.close();
			this.cerrar();
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Listando salas");
		}
		return listaSalas;
	}

	public int altaReserva(Reserva reserva) throws ErrorBaseDatos {
		String cadenaSQL = "INSERT INTO reservas (precio, entradas, sala, telefono) VALUES(" + reserva.getPrecio()
				+ ", " + reserva.getEntradas() + ", " + reserva.getSala() + ", " + reserva.getTelefono() + ")";
		try {
			this.abrir();
			s = c.createStatement();
			int filas = s.executeUpdate(cadenaSQL);
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("No se puede realizar la reserva");
		}
	}

	public int modificarPlazasEnSala(int plazas, int sala) throws ErrorBaseDatos {
		String cadenaSQL = "UPDATE salas SET plazas_ocupadas = plazas_ocupadas + " + plazas + " WHERE sala = " + sala;
		try {
			this.abrir();
			s = c.createStatement();
			int filas = s.executeUpdate(cadenaSQL);
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("No se ha podido modificar las plazas de la sala " + sala);
		}
	}
}
