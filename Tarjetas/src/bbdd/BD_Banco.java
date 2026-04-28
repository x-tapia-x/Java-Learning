package bbdd;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;

import banco.ErrorBaseDatos;
import modelos.*;

import java.time.*;

public class BD_Banco extends BD_Conector {

	private static Statement s;
	private static ResultSet reg;

	public BD_Banco(String file) {
		super(file);
	}

	public ArrayList<Cuenta> infoCuentas(String dni) throws ErrorBaseDatos {
		ArrayList<Cuenta> listaCuentas = new ArrayList<Cuenta>();
		String cadenaSQL = "SELECT * FROM cuentas WHERE titular1 = '" + dni + "' OR titular2 = '" + dni
				+ "' OR titular3 = '" + dni + "'";
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				listaCuentas.add(new Cuenta(reg.getInt("número"), reg.getString("titular1"), reg.getString("titular2"),
						reg.getString("titular3"), reg.getDouble("saldo"), reg.getDate("fecha").toLocalDate()));
			}
			s.close();
			this.cerrar();
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Listando alumnos curso");
		}
		return listaCuentas;
	}

	public Cuenta consultarCuenta(int numCuenta) throws ErrorBaseDatos {
		Cuenta cuenta = null;
		String cadenaSQL = "SELECT * FROM cuentas WHERE número = " + numCuenta;
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			if (reg.next()) {
				cuenta = new Cuenta(reg.getInt("número"), reg.getString("titular1"), reg.getString("titular2"),
						reg.getString("titular3"), reg.getDouble("saldo"), reg.getDate("fecha").toLocalDate());
			}
			s.close();
			this.cerrar();
			return cuenta;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Listando buscar cuenta");
		}
	}

	public Tarjeta consultarTarjeta(int numTarjeta) throws ErrorBaseDatos {
		Tarjeta tarjeta = null;
		String cadenaSQL = "SELECT * FROM tarjetas WHERE numero = " + numTarjeta;
		char tipo;
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			if (reg.next()) {
				tipo = reg.getString("tipo").charAt(0);
				switch (tipo) {
				case 'C':
					tarjeta = new Credito(reg.getInt("numero"), reg.getInt("cuenta"), reg.getString("titular"),
							reg.getDouble("limite"), tipo, reg.getDate("caducidad").toLocalDate(),
							reg.getString("clave"), reg.getBoolean("bloqueada"));
					break;
				case 'D':
					tarjeta = new Debito(reg.getInt("numero"), reg.getInt("cuenta"), reg.getString("titular"),
							reg.getDouble("limite"), tipo, reg.getDate("caducidad").toLocalDate(),
							reg.getString("clave"), reg.getBoolean("bloqueada"));
					break;
				}
			}
			s.close();
			this.cerrar();
			return tarjeta;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Consutando Tarjeta");
		}
	}

	public int altaTajeta(Tarjeta tar) throws ErrorBaseDatos {
		String cadenaSQL = "INSERT INTO tarjetas VALUES('" + tar.getNumero() + "','" + tar.getCuenta() + "','"
				+ tar.getTitular() + "','" + tar.getLimite() + "','" + tar.getTipo() + "','" + tar.getCaducidad()
				+ "','" + tar.getClave() + "'," + tar.isBloqueada() + ")";
		try {
			this.abrir();
			s = c.createStatement();
			int filas = s.executeUpdate(cadenaSQL);
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("No se puede realizar el alta");
		}
	}

	public int sacarDineroDebito(Movimiento m) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT saldo, cuenta FROM cuentas c join tarjetas t on c.número= t.cuenta where numero = "
				+ m.getTarjeta();
		int num = 0;
		double saldo;
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			if (reg.next()) {
				saldo = reg.getDouble("saldo");
				if (saldo - m.getImporte() < 0) {
					num = -1; // saldo insuficiente
				} else {
					// UPDATE cuentas SET saldo = saldo - 100 where número = 1;
					int numCuenta = reg.getInt("cuenta");
					cadenaSQL = "UPDATE cuentas SET saldo = saldo - " + m.getImporte() + " WHERE número = " + numCuenta;
					s = c.createStatement();
					num = s.executeUpdate(cadenaSQL);
				}
			}
			s.close();
			this.cerrar();
			return num;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Error a Sacar dinero Debito");
		}
	}

	public int registrarMovimiento(Movimiento m) throws ErrorBaseDatos {
		String cadenaSQL = "INSERT INTO movimientos (tarjeta, cargado, importe, fecha) VALUES (" + m.getTarjeta() + ", "
				+ m.isCargado() + ", " + m.getImporte() + ", '" + m.getFecha() + "')";
		int filas;
		double saldo;
		try {
			this.abrir();
			s = c.createStatement();
			filas = s.executeUpdate(cadenaSQL);
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Error al registrar movimiento");
		}
	}

	public ArrayList<Movimiento> recorgerMovimientosNoCargados(int numTarjeta) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT * FROM movimientos WHERE tarjeta = " + numTarjeta + " AND cargado = 0";
		ArrayList<Movimiento> movimientos = new ArrayList<Movimiento>();
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				movimientos.add(new Movimiento(reg.getInt("tarjeta"), reg.getBoolean("cargado"),
						reg.getDouble("importe"), reg.getDate("fecha").toLocalDate()));
			}
			s.close();
			this.cerrar();
			return movimientos;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Error a Sacar dinero Debito");
		}
	}

	public int cargarMovimientos(int numTarjeta) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT SUM(importe) sumaimporte FROM movimientos WHERE tarjeta = " + numTarjeta
				+ " AND cargado = 0";
		ArrayList<Movimiento> movimientos = new ArrayList<Movimiento>();
		double importe;
		int filas = 0;
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			if (reg.next()) {
				importe = reg.getDouble("sumaimporte");
				cadenaSQL = "UPDATE movimientos SET cargado = 1 WHERE tarjeta = " + numTarjeta + " AND cargado = 0";
				s.executeUpdate(cadenaSQL);
				cadenaSQL = "SELECT número FROM cuentas c JOIN tarjetas t ON c.número = t.cuenta WHERE numero = "
						+ numTarjeta;
				reg = s.executeQuery(cadenaSQL);
				if (reg.next()) {
					cadenaSQL = "UPDATE cuentas SET saldo = saldo - " + importe + " WHERE número = "
							+ reg.getInt("número");
					filas = s.executeUpdate(cadenaSQL);
				}
			}
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Error a Sacar dinero Debito");
		}
	}

	public int cargarMovimiento(Movimiento m) throws ErrorBaseDatos {
		String cadenaSQL = "UPDATE movimientos SET cargado = 1 WHERE movimiento = " + m.getNumero();
		int filas;
		double saldo;
		try {
			this.abrir();
			s = c.createStatement();
			filas = s.executeUpdate(cadenaSQL);
			s.close();
			this.cerrar();
			return filas;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Error al registrar movimiento");
		}
	}
	// tambien se podria hacer el caso donde se pasa el número de Tarjetas y se
	// estable todos a 1 con ese número de tarjeta

	public ArrayList<Tarjeta> tarjetarPorNombreTitular(String nombreTitular) throws ErrorBaseDatos {
		String cadenaSQL = "SELECT * FROM tarjetas WHERE titular = '" + nombreTitular + "';";
		ArrayList<Tarjeta> listaTarjetas = new ArrayList<Tarjeta>();
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			while (reg.next()) {
				if (reg.getString("tipo").charAt(0) == 'D')
					listaTarjetas.add(new Credito(reg.getInt("numero"), reg.getInt("cuenta"), reg.getString("titular"),
							reg.getDouble("limite"), reg.getString("tipo").charAt(0),
							reg.getDate("caducidad").toLocalDate(), reg.getString("clave"),
							reg.getBoolean("bloqueada")));
				if (reg.getString("tipo").charAt(0) == 'C')
					listaTarjetas.add(new Debito(reg.getInt("numero"), reg.getInt("cuenta"), reg.getString("titular"),
							reg.getDouble("limite"), reg.getString("tipo").charAt(0),
							reg.getDate("caducidad").toLocalDate(), reg.getString("clave"),
							reg.getBoolean("bloqueada")));
			}
			/*
			 * reg.getInt("numero"), reg.getInt("cuenta"), reg.getString("titular"),
			 * reg.getString("tipo").charAt(0), reg.getDate("fecha").toLocalDate(),
			 * reg.getInt("caducidad"), reg.getInt("clave"), reg.getBoolean("bloqueada")
			 */
			s.close();
			this.cerrar();
			return listaTarjetas;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Error a Sacar dinero Debito");
		}
	}

	public int maxNumTarjeta() throws ErrorBaseDatos {
		String cadenaSQL = "SELECT max(numero) nummax FROM tarjetas ";
		int num = 0;
		try {
			this.abrir();
			s = c.createStatement();
			reg = s.executeQuery(cadenaSQL);
			if (reg.next()) {
				num = reg.getInt("nummax");
			}
			s.close();
			this.cerrar();
			return num;
		} catch (SQLException e) {
			System.out.println(e);
			throw new ErrorBaseDatos("Error a buscar el número de tarjeta más altos");
		}
	}
}
