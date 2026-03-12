package trimestre_2.controlFicheros;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class controlFicheros2_V2 {

	public static void main(String[] args) throws IOException {
		Path dir1 = Paths.get("dir1");
		Path dir2 = Paths.get("dir2");
		ArrayList<String> rutas = new ArrayList<String>();
		HashSet<String> rutasUnidas = new HashSet<String>();
		HashMap<String, Integer> contRutas = new HashMap<String, Integer>();
		if (!Files.exists(dir1)) {
			System.out.println(dir1.getFileName() + " no existe");
		} else {
			if (!Files.exists(dir2)) {
				System.out.println(dir2.getFileName() + " no existe");
			} else {
				if (!Files.isDirectory(dir1)) {
					System.out.println(dir1.getFileName() + " no es un directorio");
				} else {
					if (!Files.isDirectory(dir2)) {
						System.out.println(dir2.getFileName() + " no es un directorio");
					}
					try {
						int cont;
						DirectoryStream<Path> stream = Files.newDirectoryStream(dir1);
						for (Path path : stream) {
							rutas.add(path.getFileName().toString());
						}
						stream = Files.newDirectoryStream(dir2);
						for (Path path : stream) {
							rutas.add(path.getFileName().toString());
						}

						for (String nombreRuta : rutas) {
							System.out.println(nombreRuta);
							rutasUnidas.add(nombreRuta);
							if (!contRutas.containsKey(nombreRuta)) {
								contRutas.put(nombreRuta, 1);
							} else {
								cont = contRutas.get(nombreRuta);
								contRutas.put(nombreRuta, ++cont);
							}
						}
						stream.close();

						System.out.println("UNICOS:");
						for (String clave : contRutas.keySet()) {
							if (contRutas.get(clave) == 1) {
								System.out.println(clave);
							}
						}

						System.out.println("EM AMBOS:");
						for (String clave : contRutas.keySet()) {
							if (contRutas.get(clave) == 2) {
								System.out.println(clave);
							}
						}

						System.out.println("TOTAL ARCHIVOS");
						for (String nombre : rutasUnidas) {
							System.out.println(nombre);
						}

					} catch (IOException x) {
						System.err.format("IOException: %s%n", x);
					}
				}
			}
		}
	}
}
