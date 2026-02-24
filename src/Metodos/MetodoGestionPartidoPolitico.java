package Metodos;

import modelo.PartidoPolitico;

public class MetodoGestionPartidoPolitico {
    private PartidoPolitico[] partidos;
    private int totalPartidos;

    public MetodoGestionPartidoPolitico(int capacidad) {
        partidos = new PartidoPolitico[capacidad];
        totalPartidos = 0;
    }

    public boolean agregar(PartidoPolitico p) {
        if (totalPartidos < partidos.length) {
            partidos[totalPartidos] = p;
            totalPartidos++;
            return true;
        }
        return false;
    }

    public int buscarPorNombre(String nombre) {
        for (int i = 0; i < totalPartidos; i++) {
            if (partidos[i].getNombre().equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    public PartidoPolitico getPartido(int pos) {
        if (pos >= 0 && pos < totalPartidos) {
            return partidos[pos];
        }
        return null;
    }

    public boolean modificar(String nombreActual, String nuevoNombre, String nuevaSigla, String nuevoRepresentante) {
        int pos = buscarPorNombre(nombreActual);
        if (pos != -1) {
            partidos[pos].setNombre(nuevoNombre);
            partidos[pos].setSigla(nuevaSigla);
            partidos[pos].setRepresentanteLegal(nuevoRepresentante);
            return true;
        }
        return false;
    }

    public boolean eliminar(String nombre) {
        int pos = buscarPorNombre(nombre);
        if (pos == -1) return false;
        for (int i = pos; i < totalPartidos - 1; i++) {
            partidos[i] = partidos[i + 1];
        }
        partidos[totalPartidos - 1] = null;
        totalPartidos--;
        return true;
    }

    public void listar() {
        if (totalPartidos == 0) {
            System.out.println("No hay partidos políticos registrados.");
            return;
        }
        for (int i = 0; i < totalPartidos; i++) {
            System.out.println(partidos[i].mostrarDatos());
            System.out.println("-------------------");
        }
    }

    public int getTotalPartidos() {
        return totalPartidos;
    }

    public PartidoPolitico[] getPartidos() {
        return partidos;
    }
}

