package Metodos;

import modelo.MiembroDeMesa;

public class MetodosMiembroDeMesa {
    private MiembroDeMesa[] miembros;
    private int totalMiembros;

    public MetodosMiembroDeMesa(int capacidad) {
        miembros = new MiembroDeMesa[capacidad];
        totalMiembros = 0;
    }

    public boolean agregar(MiembroDeMesa m) {
        if (totalMiembros < miembros.length) {
            miembros[totalMiembros] = m;
            totalMiembros++;
            return true;
        }
        return false;
    }

    // Búsqueda por nombre completo (puede haber duplicados, pero simplificamos)
    public int buscarPorNombre(String nombres, String apellidos) {
        for (int i = 0; i < totalMiembros; i++) {
            if (miembros[i].getNombres().equalsIgnoreCase(nombres) &&
                miembros[i].getApellidos().equalsIgnoreCase(apellidos)) {
                return i;
            }
        }
        return -1;
    }

    public MiembroDeMesa getMiembro(int pos) {
        if (pos >= 0 && pos < totalMiembros) {
            return miembros[pos];
        }
        return null;
    }

    public boolean modificar(int pos, String nuevosNombres, String nuevosApellidos, String nuevoTipo) {
        if (pos >= 0 && pos < totalMiembros) {
            miembros[pos].setNombres(nuevosNombres);
            miembros[pos].setApellidos(nuevosApellidos);
            miembros[pos].setTipo(nuevoTipo);
            return true;
        }
        return false;
    }

    public boolean eliminar(int pos) {
        if (pos < 0 || pos >= totalMiembros) return false;
        for (int i = pos; i < totalMiembros - 1; i++) {
            miembros[i] = miembros[i + 1];
        }
        miembros[totalMiembros - 1] = null;
        totalMiembros--;
        return true;
    }

    public void listar() {
        if (totalMiembros == 0) {
            System.out.println("No hay miembros de mesa registrados.");
            return;
        }
        for (int i = 0; i < totalMiembros; i++) {
            System.out.println(miembros[i].mostrarDatos());
            System.out.println("-------------------");
        }
    }

    public int getTotalMiembros() {
        return totalMiembros;
    }

    public MiembroDeMesa[] getMiembros() {
        return miembros;
    }
}