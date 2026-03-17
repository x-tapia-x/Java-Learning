package TapiaGeisonR5R6;

import static java.nio.file.StandardOpenOption.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

public class Main {
	// Geison Tapia
	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		String nombreDir = "Geison";
		String nombrePedidos = "pedidos.txt";
		Path dir = Paths.get(nombreDir);
		Path file = Paths.get(nombreDir + "/" + nombrePedidos);
		Charset charset = Charset.forName("UTF-8");
		DirectoryStream<Path> stream1;
		BufferedReader reader = null;
		BufferedWriter writer = null;

		int numPedido;
		double precio, importeTotal;
		String codUser, destino;

		if (Files.exists(dir)) {
			if (Files.isDirectory(dir)) {
				try {
					stream1 = Files.newDirectoryStream(dir);
					for (Path path : stream1) {
						if (Files.isRegularFile(path)) {
							// solo archivos???

							String nombre = path.getFileName().toString();

							if (!nombre.equals(nombrePedidos)) {
								Files.delete(path);
								System.out.println("Eliminado: " + path.getFileName());
							}
						}
					}

					reader = Files.newBufferedReader(file, charset);
					String line = null;
					String[] datos;
					LinkedList<Pedido> pedidos = new LinkedList<Pedido>();
					HashSet<String> destinos = new HashSet<String>();
					HashMap<String, Double> importesTotales = new HashMap<String, Double>();
					int pos;
					while ((line = reader.readLine()) != null) {
						datos = line.split(",");
						if (datos.length == 4) {
							try {
								numPedido = Integer.parseInt(datos[0]);
								precio = Double.parseDouble(datos[1]);
								codUser = datos[2];
								destino = datos[3];
								if (codUser.matches("[a-zA-Z]{5,6}\\d{1,2}")) {
									pos = buscarPos(pedidos, codUser, numPedido);
									pedidos.add(pos, new Pedido(numPedido, precio, codUser, destino));
									destinos.add(destino);
									if (importesTotales.containsKey(codUser)) {
										importeTotal = importesTotales.get(codUser);
										importesTotales.put(codUser, importeTotal + precio);
									} else {
										importesTotales.put(codUser, precio);
									}
								} else {
									System.out.println("Error en el formato del código de usuario -> " + line);
								}
							} catch (NumberFormatException e) {
								System.out.println("Error en el formato del Número -> " + line);
							}
						} else {
							System.out.println(
									"Error en la cantidad de datos -> " + line + " Tamaño: " + datos.length + "/4");
						}
					}

					System.out.println(" ======= Pedidos ======= ");
					Iterator<Pedido> it = pedidos.iterator();
					while (it.hasNext()) {
						System.out.println(it.next());
					}
					System.out.println(" ======= Destinos Únicos ======= ");
					Iterator<String> it2 = destinos.iterator();
					while (it2.hasNext()) {
						System.out.println(it2.next());
					}
					System.out.println(" ======= Importe Totales ======= ");
					for (String user : importesTotales.keySet()) {
						System.out.println(user + ": " + importesTotales.get(user) + "€");
					}

					Iterator<Pedido> pedido = pedidos.iterator();
					String linea;
					while (pedido.hasNext()) {
						Pedido p = pedido.next();
						Path fileUser = Paths.get("Geison/" + p.getCodUser() + ".txt");
						writer = Files.newBufferedWriter(fileUser, charset, CREATE, WRITE, APPEND);
						linea = "Número:" + p.getNumPedido() + ", importe:" + p.getPrecio();
						writer.write(linea);
						writer.newLine();
						writer.close();
					}
				} catch (IOException x) {
					System.out.println("Error de permisos");
				}
			} else {
				System.out.println("No es un directorio");
			}
		} else {
			System.out.println("No existe");
		}
	}

	public static int buscarPos(LinkedList<Pedido> LL, String nombre, int numPedido) {
		int i, pos;
		for (i = 0; i < LL.size(); i++) {
			pos = LL.get(i).getCodUser().compareTo(nombre);
			if (pos >= 0) {
				if (LL.get(i).getCodUser().equals(nombre)) {
					if (LL.get(i).getNumPedido() > numPedido) {
						return i;
					}
				} else {
					return i;
				}
			}
		}
		return LL.size();
	}
}
