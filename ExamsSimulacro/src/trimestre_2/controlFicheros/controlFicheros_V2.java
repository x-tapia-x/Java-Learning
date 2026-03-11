package trimestre_2.controlFicheros;

import static java.nio.file.StandardOpenOption.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

public class controlFicheros_V2 {

	public static void main(String[] args) throws IOException {

		HashMap<String, Propietario> propietarios = new HashMap<String, Propietario>();
		LinkedList<Auto> autos = new LinkedList<Auto>();

		Path file = Paths.get("propietario.info");
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;
		BufferedWriter writer = null;

		try {
			reader = Files.newBufferedReader(file, charset);
			String line = null;
			String[] datos;
			while ((line = reader.readLine()) != null) {
				datos = line.split(",");
				propietarios.put(datos[0], new Propietario(datos));
			}

			file = Paths.get("auto.info");
			reader = Files.newBufferedReader(file, charset);

			LocalDate fechaCompra;
			String matricula, DNIpropietario;
			Double precio;

			while ((line = reader.readLine()) != null) {
				datos = line.split(",");

				DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/LL/yyyy");
				int pos;
				try {
					DNIpropietario = datos[3];
					if (!propietarios.containsKey(DNIpropietario)) {
						throw new errorLog("Error: Usuario no encontrado");
					}

					try {
						fechaCompra = LocalDate.parse(datos[1], patron);
						precio = Double.parseDouble(datos[2]);
						matricula = datos[0];
						pos = ordenarPorFechaPrecio(autos, fechaCompra, precio);
						autos.add(pos, new Auto(matricula, fechaCompra, precio, DNIpropietario));
					} catch (DateTimeParseException e) {
						throw new errorLog("Error: Fecha con formato incorrecto");
					}
				} catch (errorLog e) {
					System.out.println(e.getMessage());
					Path fileLog = Paths.get("log.txt");
					writer = Files.newBufferedWriter(fileLog, charset, APPEND);
					writer.write(line + " --> " + e.getMessage());
					writer.newLine();
					writer.close();
				}
			}

		} catch (IOException x) {
			System.err.format("IOException: %s%n", x);
		} finally {

			if (reader != null) {
				reader.close();
			}

			if (writer != null) {
				writer.close();
			}
		}
		String linea;
		Path fileBaratos = Paths.get("baratos.txt");
		if (!Files.exists(fileBaratos)) {
			System.out.println("No existe " + fileBaratos.getFileName());
		} else {
			writer = Files.newBufferedWriter(fileBaratos, charset, APPEND);
			for (Auto auto : autos) {
				if (auto.getPrecio() < 2000) {
					String DNIpropietario = auto.getDNIpropietario();
					Propietario p = propietarios.get(DNIpropietario);
					linea = auto.getMatricula();
					// lo cabamos, tenemos que pones DNI, FECHA, PRECIO, MATRICULA, NOMBRE, APELLIDO
				}
			}
		}
	}

	public static int ordenarPorFechaPrecio(LinkedList<Auto> autos, LocalDate fecha, double precio) {
		for (int i = 0; i < autos.size(); i++) {
			if (autos.get(i).getFechaCompra().isAfter(fecha)) {
				return i;
			} else {
				if (autos.get(i).getFechaCompra().isEqual(fecha)) {
					if (autos.get(i).getPrecio() > precio) {
						return i;
					}
				}
			}
		}
		return autos.size();
	}
}
