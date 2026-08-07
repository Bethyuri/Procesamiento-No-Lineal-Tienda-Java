package ec.edu.puce.modelo;

import java.util.ArrayList;
import java.util.List;

public class Categoria {

    private String nombre;
    private List<Categoria> subCategorias;
    private List<Producto> productos;

    public Categoria() {
        this.subCategorias = new ArrayList<>();
        this.productos = new ArrayList<>();
    }

    public Categoria(String nombre) {
        this.nombre = nombre;
        this.subCategorias = new ArrayList<>();
        this.productos = new ArrayList<>();
    }

    public void addSubCategoria(Categoria subCategoria) {
        this.subCategorias.add(subCategoria);
    }

    public void addProducto(Producto producto) {
        this.productos.add(producto);
    }

    public void showSubCategorias(String prefijo) {
        System.out.println(prefijo + "-- " + nombre);

        for (Categoria categoria : this.subCategorias) {
            categoria.showSubCategorias(prefijo + "|   ");
        }
    }

    public Categoria searchSubCategoria(String nombreCategoriaBuscada) {

        if (nombreCategoriaBuscada.equalsIgnoreCase(this.nombre)) {
            return this;
        }

        for (Categoria subCategoria : this.subCategorias) {
            Categoria categoriaEncontrada =
                    subCategoria.searchSubCategoria(nombreCategoriaBuscada);

            if (categoriaEncontrada != null) {
                return categoriaEncontrada;
            }
        }

        return null;
    }

    public Producto searchProducto(String nombreProductoBuscado) {

        // Busca primero en los productos de esta categoría
        for (Producto producto : this.productos) {
            if (producto.getNombre().equalsIgnoreCase(nombreProductoBuscado)) {
                return producto;
            }
        }

        // Si no está aquí, busca en las subcategorías
        for (Categoria subCategoria : this.subCategorias) {
            Producto productoEncontrado =
                    subCategoria.searchProducto(nombreProductoBuscado);

            if (productoEncontrado != null) {
                return productoEncontrado;
            }
        }

        return null;
    }

    public String getNombre() {
        return nombre;
    }
}