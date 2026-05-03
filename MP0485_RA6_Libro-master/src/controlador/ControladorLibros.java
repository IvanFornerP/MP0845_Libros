/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.HashMap;
import java.util.Iterator;
import modelo.Libro;
import modelo.LibroException;
import persistencia.FicheroLibros;


public class ControladorLibros {

    private static HashMap<String, Libro> inventarioLibros = new HashMap<>();
    private static FicheroLibros fl = new FicheroLibros();

    public static void guardar() {
        fl.guardar(inventarioLibros);
    }

    public static void cargar() {
        fl.crearFichero();
        inventarioLibros = fl.cargar();
    }

    public static void agregar(String isbn, Libro libro) throws LibroException {
        Libro l = buscar(libro.getTitulo());

        if (l != null) {
            throw new LibroException("El libro con titulo " + l.getTitulo() + " ya existe");
        }

        inventarioLibros.put(isbn, libro);
    }

    public static Libro buscar(String titulo) {
        Iterator it = inventarioLibros.keySet().iterator();
        while (it.hasNext()) {
            String key = (String) it.next();
            if (inventarioLibros.get(key).getTitulo().equals(titulo)) {
                return inventarioLibros.get(key);
            }
        }
        return null;
    }

    public static void eliminar(String titulo) throws LibroException {
        Libro l = buscar(titulo);

        if (l == null) {
            throw new LibroException("El libro con titulo " + titulo + " no existe");
        }

        inventarioLibros.remove(l.getIsbn());
    }

    public static void actualizar(String titulo, double precio, int cantidad) throws LibroException {
        Libro l = buscar(titulo);

        inventarioLibros.get(l.getIsbn()).setPrecio(precio);
        inventarioLibros.get(l.getIsbn()).setCantidadEnInventario(cantidad);
    }
}
