/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package semana12___sistemadegestiondebibliotecadigital;

/**
 *
 * @author Will Mzzl
 */

import java. util.*;

public class Biblioteca {
    private Map<String, Libro> catalogoPorIsbn;
    private Map<String, Usuario> usuariosPorId;
    private Set<String> isbnsPrestados;
    
    public Biblioteca(){
        catalogoPorIsbn = new HashMap<>();
        usuariosPorId = new HashMap<>();
        isbnsPrestados = new HashSet<>();
    }
    
    //Añadir libro
    public void añadirLibro(Libro libro){
        catalogoPorIsbn.put(libro.getIsbn(), libro);
        System.out.print("Libro añadido; " + libro);
    }
    
    //Quitar libro
    public void quitarlibro(String isbn){
        if (catalogoPorIsbn.containsKey(isbn)){
            catalogoPorIsbn.remove(isbn);
            System.out.println("libro quitado: " + isbn);
        } else {
            System.out.println("No se encontro el libro con ISBN: " + isbn);
        }
    }
    
    // Registrar usuario
    public void registrarUsuario(Usuario u) {
        usuariosPorId.put(u.getId(), u);
        System.out.println("Usuario registrado: " + u);
    }
    
    //Dar Baja Usuario
     public void darBajaUsuario(String id) {
        if (usuariosPorId.containsKey(id)) {
            usuariosPorId.remove(id);
            System.out.println("Usuario dado de baja: " + id);
        } else {
            System.out.println("No se encontró usuario con ID: " + id);
        }
    }

    // Prestar libro
    public void prestarLibro(String idUsuario, String isbn) {
        Usuario u = usuariosPorId.get(idUsuario);
        Libro l = catalogoPorIsbn.get(isbn);

        if (u == null) {
            System.out.println("Usuario no encontrado");
            return;
        }
        if (l == null) {
            System.out.println("Libro no encontrado");
            return;
        }
        if (isbnsPrestados.contains(isbn)) {
            System.out.println("El libro ya está prestado");
            return;
        }

        u.prestarLibro(isbn);
        isbnsPrestados.add(isbn);
        System.out.println("Libro prestado: " + l.getTitulo() + " a " + u.getNombre());
    }

    // Devolver libro
    public void devolverLibro(String idUsuario, String isbn) {
        Usuario u = usuariosPorId.get(idUsuario);
        if (u == null || !u.getIsbnsPrestados().contains(isbn)) {
            System.out.println("No se puede devolver, libro no prestado por este usuario");
            return;
        }
        u.devolverLibro(isbn);
        isbnsPrestados.remove(isbn);
        System.out.println("Libro devuelto: " + isbn + " por " + u.getNombre());
    }

    // Buscar por título
    public List<Libro> buscarPorTitulo(String texto) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                resultados.add(l);
            }
        }
        return resultados;
    }

    // Buscar por autor
    public List<Libro> buscarPorAutor(String texto) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getAutor().toLowerCase().contains(texto.toLowerCase())) {
                resultados.add(l);
            }
        }
        return resultados;
    }

    // Buscar por categoría
    public List<Libro> buscarPorCategoria(String texto) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getCategoria().toLowerCase().contains(texto.toLowerCase())) {
                resultados.add(l);
            }
        }
        return resultados;
    }

    // Listar prestados de un usuario
    public List<Libro> listarPrestados(String idUsuario) {
        Usuario u = usuariosPorId.get(idUsuario);
        List<Libro> prestados = new ArrayList<>();
        if (u != null) {
            for (String isbn : u.getIsbnsPrestados()) {
                prestados.add(catalogoPorIsbn.get(isbn));
            }
        }
        return prestados;
    }
}
