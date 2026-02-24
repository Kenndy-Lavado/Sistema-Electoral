package Metodos;

import modelo.Candidato;

public class MetodosCandidatos {
    private Candidato[] candidatos;
    private int totalCandidatos;

    public MetodosCandidatos(int capacidad) {
        candidatos = new Candidato[capacidad];
        totalCandidatos = 0;
    }

    // Agregar un candidato al arreglo
    public boolean agregar(Candidato c) {
        if (totalCandidatos < candidatos.length) {
            candidatos[totalCandidatos] = c;
            totalCandidatos++;
            return true;
        }
        return false; // No hay espacio
    }

    // Buscar un candidato por DNI (retorna la posición o -1 si no existe)
    public int buscarPorDni(String dni) {
        for (int i = 0; i < totalCandidatos; i++) {
            if (candidatos[i].getDni().equals(dni)) {
                return i;
            }
        }
        return -1;
    }

    // Obtener un candidato por su posición
    public Candidato getCandidato(int pos) {
        if (pos >= 0 && pos < totalCandidatos) {
            return candidatos[pos];
        }
        return null;
    }

    // Modificar los datos de un candidato (excepto DNI que es identificador)
    public boolean modificar(String dni, String nuevosNombres, String nuevosApellidos) {
        int pos = buscarPorDni(dni);
        if (pos != -1) {
            candidatos[pos].setNombres(nuevosNombres);
            candidatos[pos].setApellidos(nuevosApellidos);
            return true;
        }
        return false;
    }

    // Eliminar un candidato por DNI (desplazando elementos)
    public boolean eliminar(String dni) {
        int pos = buscarPorDni(dni);
        if (pos == -1) {
            return false;
        }
        // Desplazar elementos a la izquierda
        for (int i = pos; i < totalCandidatos - 1; i++) {
            candidatos[i] = candidatos[i + 1];
        }
        candidatos[totalCandidatos - 1] = null;
        totalCandidatos--;
        return true;
    }

    // Listar todos los candidatos (imprime en consola)
    public void listar() {
        if (totalCandidatos == 0) {
            System.out.println("No hay candidatos registrados.");
            return;
        }
        for (int i = 0; i < totalCandidatos; i++) {
            System.out.println(candidatos[i].mostrarDatos());
            System.out.println("-------------------");
        }
    }

    // Getters
    public int getTotalCandidatos() {
        return totalCandidatos;
    }

    public Candidato[] getCandidatos() {
        return candidatos;
    }
}