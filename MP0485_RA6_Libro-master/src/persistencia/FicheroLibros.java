/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import modelo.Libro;
import java.util.HashMap;
import java.util.Iterator;


public class FicheroLibros {

    private static String ruta = System.getProperty("user.dir");
    private static String separador = File.separator;
    private static File carpeta = new File(ruta + separador + "data");
    private static File archivo = new File(ruta + separador + "data" + separador + "libros.txt");

    public static void crearFichero() {
        try {
            if (!carpeta.exists()) {
                carpeta.mkdir();
            }

            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error al crear: " + e.getMessage());
        }
    }

    public static void guardar(HashMap<String, Libro> inventarioLibros) {
        try {
            FileWriter fw = new FileWriter(archivo, false);
            BufferedWriter bw = new BufferedWriter(fw);
            Iterator<String> it = inventarioLibros.keySet().iterator();
            while (it.hasNext()) {
                String clave = it.next();
                Libro libro = inventarioLibros.get(clave);

                bw.write(clave + ";" + libro.toString());
                bw.newLine();
                bw.flush();
            }

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public static HashMap<String, Libro> cargar() {
        HashMap<String, Libro> inventario = new HashMap<>();
        try {
            FileReader fr = new FileReader(archivo);
            BufferedReader br = new BufferedReader(fr);
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                Libro libro = new Libro(partes[0], Double.parseDouble(partes[2]), Integer.parseInt(partes[3]), partes[4]);
                inventario.put(partes[4], libro);
            }

        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }

        return inventario;
    }
}
