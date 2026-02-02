import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
         // CRUD - Create , Read , Update , Delete -- hay que saber hacer todas
        Scanner sc = new Scanner(System.in);
        char opcion;
        ArrayList<Libro> biblioteca = new ArrayList<>();
        HashSet<Autor> autores = new HashSet<>();

        do {
            System.out.println(" --- Menú Biblioteca--- \n" +
                    "a. Añadir libro.\n" +
                    "b. Mostrar todos.\n" +
                    "c. Buscar libro por isbn.\n" +
                    "d. Eliminar libro por isbn.\n" +
                    "e. Vaciar lista.\n" +
                    "f. Salir.");
            System.out.println("Elige una opción: ");
            opcion = sc.nextLine().toLowerCase().charAt(0);
            switch (opcion) {
                case 'a':
                    anyadirLibro(biblioteca, sc, autores);
                    break;
                case 'b':
                    mostrarTodos(biblioteca);
                    break;
                case 'c':
                    buscarLibro(biblioteca, sc);
                    break;
                case 'd':
                    eliminarLibro(biblioteca, sc);
                    break;
                case 'e':
                    vaciarLista(biblioteca);
                    break;
                case 'f':
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción incorrecta");
                    break;
            }
        } while (opcion != 'f');
    }

    private static void vaciarLista(ArrayList<Libro> biblioteca) {
        int contador = biblioteca.size();
        biblioteca.clear();
        System.out.println("Borradoes " + contador + " libros de la bilbioteca");
    }

    private static void mostrarTodos(ArrayList<Libro> biblioteca) {
        System.out.println(" --- Lista de libros completo ---");
        for (Libro libro : biblioteca) {
            System.out.println(libro); //  o  libro.toString()
            // o libro.mostrarInfo();
            System.out.println("-----------------------------------");
        }
    }

    private static void buscarLibro(ArrayList<Libro> biblioteca, Scanner sc) {
        System.out.println("--- Buscar libro ---");
        System.out.println("1 - para buscar isbn\n" +
                "2 - buscar por autor\n");
        int opcion1 = sc.nextInt();
        if (opcion1 == 1) {
            System.out.println("Dime el ISBN: ");
            int isbn = sc.nextInt();
            Iterator<Libro> it = biblioteca.iterator();
            Libro libro;
            while (it.hasNext()) {
                libro = it.next();
                if (libro.getIsbn() == isbn) {
                    System.out.println(libro); // o libro.toString();
                }
            }
        } else {
            System.out.println("Dime el nombre del autor: ");
            String nomAutor = sc.nextLine();
            Iterator<Libro> it = biblioteca.iterator();
            Libro libro;
            while (it.hasNext()) {
                libro = it.next();
                if (libro.getAutor().getNombre().equals(nomAutor)) {
                    System.out.println(libro); // o libro.toString();
                }
            }
        }
    }

    private static void eliminarLibro(ArrayList<Libro> biblioteca, Scanner sc) {
        System.out.println("--- Eliminar libro ---");
        System.out.println("Dime el ISBN: ");
        int isbn = sc.nextInt();
        sc.nextLine();

        Iterator<Libro> it = biblioteca.iterator();
        Libro libro;
        while (it.hasNext()) {
            libro = it.next();
            if (libro.getIsbn() == isbn) {
                it.remove();
                System.out.println("Libro con ISBN" + isbn + " se ha borrado correctamente");
            }
        }
    }


    private static void anyadirLibro(ArrayList<Libro> biblioteca, Scanner sc, HashSet<Autor> autores) {
        System.out.println("--- Añadir libro ---");
        System.out.println("Dime el nombre: ");
        String titulo = sc.nextLine();

        System.out.println("Dime el nombre del autor: ");
        String nombreAutor = sc.nextLine();
        System.out.println("Dime el nombre del autor: ");
        String nacionAutor = sc.nextLine();
        Autor autorLib = crearAutor(nombreAutor, nacionAutor, autores);
        autores.add(autorLib);

        System.out.println("Dime el numero de paginas: ");
        int numPaginas = sc.nextInt();
        System.out.println("Dime la valoracion: ");
        int valoracion = sc.nextInt();
        System.out.println("Dime el isbn: ");
        int isbn = sc.nextInt();
        sc.nextLine();

        Libro libro = new Libro(titulo, autorLib, numPaginas, valoracion, isbn);
        biblioteca.add(libro);
    }


    private static Autor crearAutor(String nombreAutor, String nacionAutor, HashSet<Autor> autores) {
        boolean existeAutor = false;
        Autor autorLib = null;
        String estilo = "literatura";
        for (Autor autor : autores) {
            if (autor.getNombre().equals(nombreAutor) && autor.getNacionalidad().equals(nacionAutor)) {
                existeAutor = true;
                autorLib = autor;
            }
        }
        if (!existeAutor) {
            autorLib = new Autor(nombreAutor, nacionAutor, estilo);
        }
        return autorLib;
    }
}
