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
				// ALTA LIBRO
				sc.nextLine();

				System.out.print("Introduce id: ");
				id = sc.nextLine();

				System.out.print("Introduce título: ");
				titulo = sc.nextLine();

				System.out.print("Introduce autor: ");
				autor = sc.nextLine();

				try {

					em.getTransaction().begin();

					Libro l1 = new Libro(id, titulo, autor);

					em.persist(l1);

					em.getTransaction().commit();

					System.out.println("Libro insertado correctamente");

				} catch (EntityExistsException | RollbackException e) {

					if (em.getTransaction().isActive()) {
						em.getTransaction().rollback();
					}

					System.out.println("Error: ya existe un libro con ese código");

				}

				break;
			case 2:
				// MOSTRAR LIBROS
				TypedQuery<Libro> consulta = em.createQuery("SELECT l FROM Libro l", Libro.class);

				List<Libro> libros = consulta.getResultList();

				for (Libro l : libros) {
					System.out.println(l);
				}

				break;
			case 3:
				// BUSCAR LIBROS POR NOMBRE
				sc.nextLine();

				System.out.print("Introduce el título a buscar: ");
				titulo = sc.nextLine();

				TypedQuery<Libro> consultaTitulo = em.createQuery("SELECT l FROM Libro l WHERE l.titulo = :titulo",
						Libro.class);

				consultaTitulo.setParameter("titulo", titulo);

				List<Libro> resultado = consultaTitulo.getResultList();

				if (resultado.isEmpty()) {
					System.out.println("No se encontró ningún libro.");
				} else {
					for (Libro l : resultado) {
						System.out.println(l);
					}
				}

				break;
			case 4:
				// MODIFICAR AUTOR
				sc.nextLine();

				System.out.print("Introduce el id del libro: ");
				id = sc.nextLine();

				Libro libro = em.find(Libro.class, id);

				if (libro != null) {

					System.out.print("Introduce el nuevo autor: ");
					autor = sc.nextLine();

					em.getTransaction().begin();

					libro.setAutor(autor);

					em.getTransaction().commit();

					System.out.println("Autor modificado correctamente");

				} else {
					System.out.println("Libro no encontrado");
				}

				break;
			case 5:
				// BORRAR LIBRO
				sc.nextLine();

				System.out.print("Introduce el id del libro a borrar: ");
				id = sc.nextLine();

				Libro libroEliminar = em.find(Libro.class, id);

				if (libroEliminar != null) {

					em.getTransaction().begin();

					em.remove(libroEliminar);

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