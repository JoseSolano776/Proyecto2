package Data;

import Model.Cliente;
import java.io.IOException;

public class ArchivoCliente {

    private final String archivo = "Cliente.txt";

    // Estados del registro
    private static final char ACTIVO = 'A';
    private static final char ELIMINADO = 'D';

    // Tamaños de los campos
    private static final int TAM_ESTADO = 1;
    private static final int TAM_CEDULA = 9;
    private static final int TAM_NOMBRE = 40;
    private static final int TAM_DIRECCION = 60;

    // Tamaño total del registro
    private static final int TAM_REGISTRO = TAM_ESTADO + TAM_CEDULA + TAM_NOMBRE + TAM_DIRECCION;

    // Registrar un cliente
    public boolean registrar(Cliente cliente) {
        if (cliente == null || cliente.getCedula() == null || cliente.getDireccion() == null || existe(cliente.getCedula())) {
            return false;
        }

        try {
            String registro = ACTIVO + ArchivoUtil.completar(cliente.getCedula(), TAM_CEDULA) + ArchivoUtil.completar(cliente.getNombre(), TAM_NOMBRE) + ArchivoUtil.completar(cliente.getDireccion(), TAM_DIRECCION);
            ArchivoUtil.agregar(archivo, registro);
            return true;

        } catch (IOException | IllegalArgumentException e) {
            return false;
        }
    }

    // Verificar si existe un cliente activo
    public boolean existe(String cedula) {
        return buscar(cedula) != null;
    }

    // Buscar un cliente por cédula
    public Cliente buscar(String cedula) {
        if (cedula == null) {
            return null;
        }
        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            for (String registro : registros) {
                if (registro.charAt(0) == ACTIVO) {
                    String datoCedula = ArchivoUtil.decodificar(registro.substring(TAM_ESTADO, TAM_ESTADO + TAM_CEDULA));
                    if (datoCedula.equals(cedula)) {
                        String nombre = ArchivoUtil.decodificar(registro.substring(TAM_ESTADO + TAM_CEDULA, TAM_ESTADO + TAM_CEDULA + TAM_NOMBRE));
                        String direccion = ArchivoUtil.decodificar(registro.substring(TAM_ESTADO + TAM_CEDULA + TAM_NOMBRE, TAM_REGISTRO));
                        return new Cliente(datoCedula, nombre, direccion);
                    }
                }
            }

        } catch (IOException | IllegalArgumentException e) {
            return null;
        }

        return null;
    }

    // Consultar todos los clientes activos
    public Cliente[] consultarTodos() {
        Cliente[] temporal = new Cliente[100];
        int contador = 0;
        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            for (String registro : registros) {
                if (registro.charAt(0) == ACTIVO && contador < temporal.length) {
                    String cedula = ArchivoUtil.decodificar(registro.substring(TAM_ESTADO, TAM_ESTADO + TAM_CEDULA));
                    String nombre = ArchivoUtil.decodificar(registro.substring(TAM_ESTADO + TAM_CEDULA, TAM_ESTADO + TAM_CEDULA + TAM_NOMBRE));
                    String direccion = ArchivoUtil.decodificar(registro.substring(TAM_ESTADO + TAM_CEDULA + TAM_NOMBRE, TAM_REGISTRO));
                    temporal[contador++] = new Cliente(cedula, nombre, direccion);
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            return new Cliente[0];
        }

        Cliente[] resultado = new Cliente[contador];
        for (int i = 0; i < contador; i++) {
            resultado[i] = temporal[i];
        }
        return resultado;
    }

    // Actualizar un cliente
    public boolean actualizar(Cliente cliente) {
        if (cliente == null || cliente.getCedula() == null) {
            return false;
        }
        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            boolean encontrado = false;
            for (int i = 0; i < registros.length; i++) {
                String registro = registros[i];
                if (registro.charAt(0) == ACTIVO) {
                    String cedula = ArchivoUtil.decodificar(registro.substring(TAM_ESTADO, TAM_ESTADO + TAM_CEDULA));
                    if (cedula.equals(cliente.getCedula())) {
                        registros[i] = ACTIVO + ArchivoUtil.completar(cliente.getCedula(), TAM_CEDULA) + ArchivoUtil.completar(cliente.getNombre(), TAM_NOMBRE) + ArchivoUtil.completar(cliente.getDireccion(), TAM_DIRECCION);
                        encontrado = true;
                        break;
                    }
                }
            }

            if (encontrado) {
                ArchivoUtil.reescribir(archivo, registros);
            }
            return encontrado;
        } catch (IOException | IllegalArgumentException e) {
            return false;
        }
    }

    // Borrado lógico de un cliente
    public boolean eliminar(String cedula) {
        if (cedula == null) {
            return false;
        }

        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            for (int i = 0; i < registros.length; i++) {
                String registro = registros[i];
                if (registro.charAt(0) == ACTIVO) {
                    String datoCedula = ArchivoUtil.decodificar(registro.substring(TAM_ESTADO, TAM_ESTADO + TAM_CEDULA));
                    if (datoCedula.equals(cedula)) {
                        registros[i] = ELIMINADO + registro.substring(1);
                        ArchivoUtil.reescribir(archivo, registros);
                        return true;
                    }
                }
            }

        } catch (IOException | IllegalArgumentException e) {
            return false;
        }
        return false;
    }

    // Depurar
    public boolean depurar() {
        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            int contador = 0;
            for (String registro : registros) {
                if (registro.charAt(0) == ACTIVO) {
                    contador++;
                }
            }
            String[] activos = new String[contador];
            int posicion = 0;
            for (String registro : registros) {
                if (registro.charAt(0) == ACTIVO) {
                    activos[posicion++] = registro;
                }
            }
            ArchivoUtil.reescribir(archivo, activos);
            return true;
        } catch (IOException | IllegalArgumentException e) {
            return false;
        }
    }
}
