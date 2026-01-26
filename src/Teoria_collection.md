# Teoria Collection 

## 1.List
**Explicacion:** Colecciones ordenadas que **permiten** duplicados
#### Tipos
**1.ArrayList-->** Acceso rapido y poco cambio, mejor modificar poco
*Ejemplo*
``` 
List<String> nombres = new ArrayList<String>();
nombres.add("Juan");
nombres.add("Pedro");
nombres.add("Maria");
System.out.println(nombres.get(2));
```
*Se usa para una lista de nombres*





**2.LinkedList-->** Lista con eliminaciones y modificaciones frecuentes, mas facil de modificar
*Ejemplo*
``` 
List<String> tareas = new LinkedList<String>();
        tareas.add("Hacer deberes");
        tareas.add("Ir a futbol");
        tareas.add("Ir a academia de ingles");
        System.out.println(tareas.get(2));
```

*Se puede usar para un historial de tareas que cambia constantemente*


---


## 2.Set
**Explicacion:** Colecciones ordenadas como List pero **NO se permiten duplicados**
#### Tipos
**1.HashSet-->** Guarda elementos unicos, **no** mantiene el orden.
*Ejemplo*
``` 
 Set<String> correos = new HashSet<>();
        correos.add("luis@gmail.com");
        correos.add("mario@gmail.com");
        correos.add("pepe@gmail.com");
        System.out.println(correos);
```
*emails unicos, sin poder ser duplicados.*



**2.TreeSet-->** Elementos unicos que se van a **ordenar automaticamente**
*Ejemplo*
``` 
 Set<Integer> numeros = new TreeSet<>();
        numeros.add(6);
        numeros.add(8);
        numeros.add(4);
        numeros.add(2);
        System.out.println(numeros);
```
*Lista de numeros que aunque no esten ordenados, se ordenan automaticamente*


---


## 3.Queue
**Explicacion:** Estructura tipo cola **(FIFO)**
#### Tipos
**1.LinkedList-->** Procesa los elementos segun el **orden de llegada**
``` 
 Queue<String> cola = new LinkedList<>();
        cola.add("Cliente 1");
        cola.add("Cliente 2");
        System.out.println(cola.poll());
```
*Cola de clientes que al primero que añadas sera el primero en salir*





**2.PriorityQueue-->** Procesa primero el elemento con mayor **prioridad**, y **no sigue orden de insercion**
``` 
Queue<Integer> prioridades = new PriorityQueue<>();
        prioridades.add(3);
        prioridades.add(1);
        prioridades.add(2);
        System.out.println(prioridades.poll());
```
*Listas de prioridades que la que tenga el numero menor será la mayor prioridad*


---


## 4.Map


**Explicacion:** No hereda de collection, guardara clave-valor
#### Tipos
**1.HashMap-->** Busquedas rapidas por clave, no mantienen el orden
``` 
Map<String, Integer> edad = new HashMap<>();
        edad.put("Marco",20);
        edad.put("Luis", 18);
        edad.put("Hugo", 19);
        System.out.println(edad.get("Marco"));
```
*Guarda usuarios-edad (clave-Valor) en este caso*





**2.TreeMap-->** Claves que se ordenaran automaticamente
``` 
Map<String, Integer> agenda = new TreeMap<>();
        agenda.put("Marco",568);
        agenda.put("Luis", 562);
        agenda.put("Jaime", 825);
        agenda.put("Ruben", 106);
        System.out.println(agenda.get("Marco"));
```
*Usuarios-Datos pero la clave los ordenara de menor a mayor*