package ejercicio_exception;

public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void setPrecio(double preciof) throws PrecioInvalidoException {
        if (preciof < 0) {
            throw new PrecioInvalidoException("El precio introducido es negativo");
        }
    }
}
