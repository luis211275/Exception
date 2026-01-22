import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ConcurrentModificationException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Stack;
import java.util.concurrent.TimeoutException;

public class Teoria {
    public static void main(String[] args) {
        try {
            int resultado = 10 / 0;
        } catch (NullPointerException e) {
            //cuando intentas acceder a un objeto null
            System.out.println("El objeto que intentas acceder es null");

        } catch (ArithmeticException e) {
            //excepcion cuando ocurre un error aritmetico
            System.out.println("Error, division por cero...");


        } catch (ArrayIndexOutOfBoundsException e) {
            //cuando se accede a una posicion invalida de una cadena
            System.out.println("Indice de String fuera de rango");

        }catch (NegativeArraySizeException e){
            //Cuando se pide en el String digitos negativos
            System.out.println("El valor que intentas acceder es negativo");


        } catch (NumberFormatException e) {
            //Cuando se intenta poner un dato pero su formato no es valido
            System.out.println("Formato de numero invalido");


        } catch (InputMismatchException e) {
            //cuando el dato ingresado no es el mismo que el esperado
            System.out.println("Tipo de dato introducido incorrecto");

        } catch (IOException e) {
            //cuando ocurre un error en la entrada o salida de archivos
            System.out.println("Error de entrada/salida");


        } catch (FileNotFoundException e) {
            //cuando no se encuentra el archivo especificado
            System.out.println("Archivo no encontrado");


        } catch (SQLException e) {
            //cuando ocurre un error al trabajar con la base de datos
            System.out.println("Error en la base de datos");


        } catch (ConcurrentModificationException e) {
            //cuando se modifica una coleccion mientras se esta intentando sobre ella
            System.out.println("Modificacion concurrente de una coleccion");


        } catch (ClassNotFoundException e) {
            //cuando no se encuentra una clase en la ejecucion
            System.out.println("Clase no encontrada");


        } catch (NoSuchElementException e) {
            //cuando se intenta acceder a un elemento que no existe como scanners
            System.out.println("Elemento no encontrado");


        } catch (TimeoutException e) {
            //Cuando una operacion tarda mas del tiempo permitido
            System.out.println("Tiempo de espera agotado");


        } catch (InterruptedException e) {
            //cuando la accion es interrumpida mientras se ejecuta
            System.out.println("Error, se ha interrumpido");


        } catch (StackOverflowError e) {
            //cuando ocurre una recursion infinita o desvordamiento de pila
            System.out.println("desvordamiento o recursion infinita");


        } catch (OutOfMemoryError e) {
            //cuando la JVM se queda sin memoria
            System.out.println("Memoria interrumpida");


        } catch (SecurityException e) {
            //cuando el programa no tiene los permisos suficientes para hacer la accion
            System.out.println("Permiso denegado");


        } catch (IllegalStateException e) {
            //cuando el metodo se ejecuta en un estado no valido
            System.out.println("Estado del metodo ilegal para ejecutar");


        } catch (UnsupportedOperationException e) {
            //cuando se intenta usar una operacion no soportada
            System.out.println("Operacion no soportada");


        } catch (IndexOutOfBoundsException e) {
            //Cuando se intenta acceder a un indice fuera de rango valido
            System.out.println("Indice fuera de rango");


        } catch (IllegalArgumentException e) {
            // cuando se pasa un argumento inválido a un metodo
            System.out.println("No se puede pasar de un argumento invalido a un metodo");


        } catch (ClassCastException e) {
            //cuando se intenta convertir un objeto a una clase incompatible
            System.out.println("no se puede convertir a una clase incompatible");


        } catch (Exception e) {
            //cualquier exepcion no contemplada anteriormente
            System.out.println("Error inesperado");
        }
    }
}
