package modelos;

import java.time.LocalDate;

import banco.ErrorBaseDatos;
import bbdd.*;

public class Debito extends Tarjeta {
	BD_Banco bd = new BD_Banco("mysql-properties.xml");

	public Debito(int numero, int cuenta, String titular, String clave) {
		super(numero, cuenta, titular, 0, 'D', LocalDate.now().plusMonths(6), clave);
	}

	public Debito(int numero, int cuenta, String titular, double limite, char tipo, LocalDate caducidad, String clave,
			boolean bloqueada) {
		super(numero, cuenta, titular, limite, tipo, caducidad, clave, bloqueada);
	}

	@Override
	public int sacarDinero(String contraseña, double dinero) throws ErrorBaseDatos {
		if (!comprobarContraseña(contraseña))
			return 2;
		if (isBloqueada())
			return 3;
		return bd.sacarDineroDebito(this.numero, dinero);
	}

}
