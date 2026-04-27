package bbdd;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;

import banco.ErrorBaseDatos;
import modelos.Credito;
import modelos.Cuenta;
import modelos.Debito;
import modelos.Movimiento;
import modelos.Tarjeta;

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
			throw new ErrorBaseDatos("Error a buscar el número de tarjeta más altos");
		}
	}

	public int registrarMovimiento(Movimiento m) throws ErrorBaseDatos {
		String cadenaSQL = "INSERT INTO movimientos (values tarjeta, cargado, importe, fecha) VALUES (" + m.getTarjeta()
				+ ", '" + m.isCargado() + "', " + m.getImporte() + "', " + m.getFecha();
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
			throw new ErrorBaseDatos("Error a buscar el número de tarjeta más altos");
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
