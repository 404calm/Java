/*Sistema de fichaje (30 puntos)
Gestión de empleados (20 puntos)
Alta y baja de empleados
Asignación de identificadores únicos
Almacenamiento de datos básicos

Registro de entrada/salida
Validación de empleado
Captura automática de hora 

Cálculo de horas trabajadas
Generación de reportes por empleado
Resumen mensual en formato texto

Registro de empleados (nombre, ID, departamento)
Sistema de fichaje básico (entrada/salida)
Cálculo automático de horas trabajadas por día
Visualización del histórico de fichajes
Generación de informe básico de asistencia
Persistencia de datos entre ejecuciones
Validación de fichajes (evitar múltiples entradas/salidas)
*/

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class GestorDatos {
    private Map<Integer, RegistroEmpleado> empleados;
    private static final String ARCHIVO_DATOS = "empleados.dat";

    public GestorDatos(){
        empleados = new HashMap<>();
        cargarDatos();
    }

    public void agregarEmpleado(String nombre, String departamento){
        int nuevoId = getNextId();
        Empleado nuevoEmpleado = new Empleado(nuevoId, nombre, departamento);
        RegistroEmpleado registro = new RegistroEmpleado(nuevoEmpleado);
        empleados.put(nuevoId, registro);
        guardarDatos();
        cargarDatos();
    }

    public void agregarfichaje(int id){
        empleados.get(id).fichar();
        guardarDatos();
        cargarDatos();
    }

    public List<Fichaje> verHistorico(int id){
        return empleados.get(id).getFichajes();
    }
    
    public int getNextId() {
        if (empleados.isEmpty()) {
        return 1;
        }       
        return Collections.max(empleados.keySet()) + 1;
    }

    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_DATOS))) {
            empleados = (HashMap<Integer, RegistroEmpleado>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            empleados = new HashMap<>();
        }
    }


    
    private void guardarDatos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DATOS))) {
            oos.writeObject(empleados);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    
}
