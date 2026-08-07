import ec.edu.puce.modelo.Categoria;
import ec.edu.puce.modelo.Producto;
import java.util.Scanner;

void main() {
    IO.println("----Amazon----\n");

    Categoria catalogo = new Categoria("Catalogo general");

    Categoria electronica = new Categoria("Electronica");
    Categoria hogar = new Categoria("Hogar");
    Categoria telefonos = new Categoria("Telefonos");

    telefonos.addProducto(
            new Producto("iPhone 18 Pro Max", 1900.00)
    );
    telefonos.addProducto(
            new Producto("Samsung S24", 1000.00)
    );
    telefonos.addProducto(
            new Producto("Xiaomi 18", 900.00)
    );

    electronica.addSubCategoria(telefonos);

    catalogo.addSubCategoria(electronica);
    catalogo.addSubCategoria(hogar);

    catalogo.showSubCategorias("");

    // Puede escribirse "hogar", "HOGAR", "Hogar", etc.
    Categoria categoriaBuscada = catalogo.searchSubCategoria("hogar");

    if (categoriaBuscada == null) {
        IO.println("No existe la categoría");
    } else {
        IO.println("Nombre categoría: " + categoriaBuscada.getNombre());
    }

    //BUSQUEDA DE PRODUCTO
    IO.println("\nIngrese el nombre del producto que desea buscar:");
    Scanner teclado = new Scanner(System.in);
    String nombreProducto = teclado.nextLine();

    Producto productoEncontrado = catalogo.searchProducto(nombreProducto);

    if (productoEncontrado == null) {
        IO.println("No existe el producto");
    } else {
        IO.println("Producto encontrado:");
        IO.println("Nombre: " + productoEncontrado.getNombre());
        IO.println("Precio: $" + productoEncontrado.getPrecio());
    }

}