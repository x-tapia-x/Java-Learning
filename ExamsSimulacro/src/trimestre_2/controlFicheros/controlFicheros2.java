package trimestre_2.controlFicheros;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;

public class controlFicheros2 {

	public static void main(String[] args) throws IOException {
		Path dir1 = Paths.get("dir1");
		Path dir2 = Paths.get("dir2");
		HashSet<String> rutas = new HashSet<String>();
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
						DirectoryStream<Path> stream = Files.newDirectoryStream(dir1);
						for (Path path : stream) {
							System.out.println(path);
							rutas.add(path.getFileName().toString());
						}
						stream = Files.newDirectoryStream(dir2);
						for (Path path : stream) {
							System.out.println(path);
							rutas.add(path.getFileName().toString());
						}

						System.out.println("-- UNICOS --");
						for (String nombre : rutas) {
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
