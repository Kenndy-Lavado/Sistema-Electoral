package Metodos;

import modelo.Eleccion;

public class MetodosEleccion {
    private Eleccion[] elecciones;
    private int totalElecciones;

    public MetodosEleccion(int capacidad) {
        elecciones = new Eleccion[capacidad];
        totalElecciones = 0;
    }

    public boolean agregar(Eleccion e) {
        if (totalElecciones < elecciones.length) {
            elecciones[totalElecciones] = e;
            totalElecciones++;
            return true;
        }
        return false;
    }

    // Buscar por tipo y fecha (puedes ajustar según necesidad)
    public int buscar(String tipo, String fecha) {
        for (int i = 0; i < totalElecciones; i++) {
            if (elecciones[i].getTipo().equalsIgnoreCase(tipo) &&
                elecciones[i].getFecha().equals(fecha)) {
                return i;
            }
        }
        return -1;
    }

    public Eleccion getEleccion(int pos) {
        if (pos >= 0 && pos < totalElecciones) {
            return elecciones[pos];
        }
        return null;
    }

    // Modificar fecha y tipo (no se modifica la lista de candidatos/mesas aquí)
    public boolean modificar(int pos, String nuevaFecha, String nuevoTipo) {
        if (pos >= 0 && pos < totalElecciones) {
            // No tenemos setters en Eleccion, habría que crearlos o hacerlo de otra forma.
            // Por ahora, no implementamos modificación.
            return false;
        }
        return false;
    }

    public boolean eliminar(int pos) {
        if (pos < 0 || pos >= totalElecciones) return false;
        for (int i = pos; i < totalElecciones - 1; i++) {
            elecciones[i] = elecciones[i + 1];
        }
        elecciones[totalElecciones - 1] = null;
        totalElecciones--;
        return true;
    }

    public void listar() {
        if (totalElecciones == 0) {
            System.out.println("No hay elecciones registradas.");
            return;
        }
        for (int i = 0; i < totalElecciones; i++) {
            System.out.println(elecciones[i].mostrarDatos());
            System.out.println("-------------------");
        }
    }

    public int getTotalElecciones() {
        return totalElecciones;
    }

    public Eleccion[] getElecciones() {
        return elecciones;
    }
}