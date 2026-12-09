/*Una fábrica necesita implementar un sistema de control para gestionar la producción y consumo de piezas. La fábrica tiene máquinas productoras que fabrican piezas y máquinas consumidoras que utilizan estas piezas. Es necesario coordinar ambos tipos de máquinas para evitar problemas de sincronización.

Requisitos Funcionales
Crear una clase Contenedor que pueda almacenar un elemento de tipo int.
El contenedor debe tener métodos sincronizados para:
Almacenar un elemento (put)
Extraer un elemento (get)
Verificar si hay un elemento disponible

Implementar una clase Productor que:
Genere números enteros secuenciales indefinidamente
Espere si el contenedor está lleno
Notifique cuando deposite un elemento

Implementar una clase Consumidor que:
Extraiga números del contenedor indefinidamente
Espere si el contenedor está vacío
Notifique cuando extraiga un elemento

Los hilos deben sincronizarse adecuadamente para evitar:
Condiciones de carrera
Interbloqueos
Pérdida de datos */


public class Fabrica {

    public static void main(String[] args) {
        Contenedor contenedor = new Contenedor();

        Productor productor = new Productor(contenedor);
        Consumidor consumidor = new Consumidor(contenedor);

        productor.start();
        consumidor.start();
    }
}