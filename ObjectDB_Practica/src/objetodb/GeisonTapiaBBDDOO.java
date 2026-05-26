package objetodb;

import javax.persistence.*;
import java.util.List;
import java.util.Scanner;

public class GeisonTapiaBBDDOO {
	public static void main(String[] args) {
		String titulo, autor, id;
		int opcion;
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("libros.odb");
		EntityManager em = emf.createEntityManager();
		do {

			System.out.println(
					"1. Alta libro\n2. Mostrar libros\n3. Buscar libro por nombre\n4. Modificar autor\n5. Borrar libro\n6. Salir");
			System.out.print("Opción: ");
			opcion = sc.nextInt();

			switch (opcion) {
			case 1:

				sc.nextLine();

				System.out.print("Introduce id: ");
				id = sc.nextLine();

				System.out.print("Introduce título: ");
				titulo = sc.nextLine();

				System.out.print("Introduce autor: ");
				autor = sc.nextLine();

				try {

					// Inicia una transacción para guardar datos
					em.getTransaction().begin();

					// Crea un nuevo objeto Libro
					Libro l1 = new Libro(id, titulo, autor);

					// Inserta el objeto en la base de datos
					em.persist(l1);

					// Confirma los cambios
					em.getTransaction().commit();

					System.out.println("Libro insertado correctamente");

				} catch (Exception e) {

					// Si ocurre un error y la transacción sigue activa,
					// se cancelan los cambios
					if (em.getTransaction().isActive()) {
						em.getTransaction().rollback();
					}

					// Muestra error cuando el ID ya existe
					System.out.println("Error: ya existe un libro con ese código");

				}

				break;
			case 2:

				// Consulta JPQL para obtener todos los libros
				TypedQuery<Libro> consulta = em.createQuery("SELECT l FROM Libro l", Libro.class);

				// Ejecuta la consulta y guarda los resultados
				List<Libro> libros = consulta.getResultList();

				// Recorre la lista y muestra cada libro
				for (Libro l : libros) {
					System.out.println(l);
				}

				break;
			case 3:

				sc.nextLine();

				System.out.print("Introduce el título a buscar: ");
				titulo = sc.nextLine();

				TypedQuery<Libro> consultaTitulo = em.createQuery("SELECT l FROM Libro l WHERE l.titulo = :titulo",
						Libro.class);

				// Sustituye :titulo por el valor introducido
				consultaTitulo.setParameter("titulo", titulo);

				List<Libro> resultado = consultaTitulo.getResultList();

				// Verifica si encontró resultados
				if (resultado.isEmpty()) {
					System.out.println("No se encontró ningún libro.");
				} else {
					// Muestra los libros encontrados
					for (Libro l : resultado) {
						System.out.println(l);
					}
				}

				break;
			case 4:

				sc.nextLine();

				System.out.print("Introduce el id del libro: ");
				id = sc.nextLine();

				// Busca el libro mediante su clave primaria (id)
				Libro libro = em.find(Libro.class, id);

				if (libro != null) {

					System.out.print("Introduce el nuevo autor: ");
					autor = sc.nextLine();

					// Inicia transacción
					em.getTransaction().begin();

					// Modifica el atributo autor
					libro.setAutor(autor);

					// Guarda cambios
					em.getTransaction().commit();

					System.out.println("Autor modificado correctamente");

				} else {
					System.out.println("Libro no encontrado");
				}

				break;
			case 5:

				sc.nextLine();

				System.out.print("Introduce el id del libro a borrar: ");
				id = sc.nextLine();

				// Busca el libro por ID
				Libro libroEliminar = em.find(Libro.class, id);

				if (libroEliminar != null) {

					// Inicia transacción
					em.getTransaction().begin();

					// Elimina el objeto de la base de datos
					em.remove(libroEliminar);

					// Guarda cambios
					em.getTransaction().commit();


					System.out.println("Libro eliminado correctamente");

				} else {
					System.out.println("Libro no encontrado");
				}

				break;
			}

		} while (opcion != 6);

		em.close();
		emf.close();
		sc.close();
	}
}