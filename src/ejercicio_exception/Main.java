package ejercicio_exception;

public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("television", 90);

        try{
            producto.setPrecio(-200);
        }catch(PrecioInvalidoException e){
            System.out.println(e.getMessage());
        }
    }
}
