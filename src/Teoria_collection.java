import java.util.*;

public class Teoria_collection {
    public static void main(String[] args) {
        //Listas-Colecciones ordenadas que permited duplicados
        //ArrayList-->Acceso rapido y poco cambio, mejor modificar poco
        List<String> nombres = new ArrayList<String>();
        nombres.add("Juan");
        nombres.add("Pedro");
        nombres.add("Maria");
        System.out.println(nombres.get(2));//Saldrá Maria
        //Se usa para una lista de nombres



        //Linked list--Lista con eliminaciones y modificaciones frecuentes, mas facil de modificar
        List<String> tareas = new LinkedList<String>();
        tareas.add("Hacer deberes");
        tareas.add("Ir a futbol");
        tareas.add("Ir a academia de ingles");
        System.out.println(tareas.get(2));
        //Se puede usar para un historial de tareas que cambia constantemente






        //Set-No se permiten duplicados
        //Hashset--> Guarda elementos unicos, no mantiene el orden.
        Set<String> correos = new HashSet<>();
        correos.add("luis@gmail.com");
        correos.add("mario@gmail.com");
        correos.add("pepe@gmail.com");
        System.out.println(correos);
        //emails unicos, sin poder ser duplicados.



        //TreeSet-->Elementos unicos que se van a ordenar automaticamente
        Set<Integer> numeros = new TreeSet<>();
        numeros.add(6);
        numeros.add(8);
        numeros.add(4);
        numeros.add(2);
        System.out.println(numeros);//te retornará 2,4,6,8 de menor a mayor
        //Lista de numeros que aunque no esten ordenados, se ordenan automaticamente






        //Queue-Estructura tipo cola (FIFO)
        //LinkedList-->Procesa los elementos segun el orden de llegada
        Queue<String> cola = new LinkedList<>();
        cola.add("Cliente 1");
        cola.add("Cliente 2");
        System.out.println(cola.poll());//Cliente 1 por orden de llegada
        //Cola de clientes que al primero que añadas sera el primero en salir



        //PriorityQueue-Procesa primero el elemento con mayor prioridad, y no sigue orden de insercion
        Queue<Integer> prioridades = new PriorityQueue<>();
        prioridades.add(3);
        prioridades.add(1);
        prioridades.add(2);
        System.out.println(prioridades.poll());//Saldra el 1 que es el de mayor prioridad
        //Listas de prioridades que la que tenga el numero menor será la mayor prioridad






        //Map- No hereda de collection, guardara clave-valor
        //HashMap--> Busquedas rapidas por clave, no mantienen el orden
        Map<String, Integer> edad = new HashMap<>();
        edad.put("Marco",20);
        edad.put("Luis", 18);
        edad.put("Hugo", 19);
        System.out.println(edad.get("Marco"));//20
        //guarda usuarios-edad (clave-Valor) en este caso

        //TreeMap--> Claves que se ordenaran automaticamente
        Map<String, Integer> agenda = new TreeMap<>();
        agenda.put("Marco",568);
        agenda.put("Luis", 562);
        agenda.put("Jaime", 825);
        agenda.put("Ruben", 106);
        System.out.println(agenda.get("Marco"));
        //Usuarios-Datos pero la clave los ordenara de menor a mayor

    }
}
