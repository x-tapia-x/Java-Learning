package Utilidades;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class utilidades {

	public static ArrayList<String> leerFichero(String nombreFichero) throws noExisteFicheroException, IOException {
		Charset charset = Charset.forName("UTF-8");
		BufferedReader reader = null;
		Path file = Paths.get(nombreFichero);
		ArrayList<String> lineas = new ArrayList<>();
		if (!Files.exists(file)) {
			throw new noExisteFicheroException("Fichero no existe: " + file.getFileName());
		}
		try {
			reader = Files.newBufferedReader(file, charset);
			String line = null;
			while ((line = reader.readLine()) != null) {
				lineas.add(line);
			}
			return lineas;
		} catch (IOException x) {
			throw x;
			// re lanza la excepcións
		} finally {
			if (reader != null) {
				reader.close();
			}
		}
	}
}
