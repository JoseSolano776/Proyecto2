package Data;

import Model.Cliente;
import Model.CuentaAhorro;
import java.io.IOException;
import java.util.Date;

public class ArchivoCuentaAhorro {

    private final String archivo = "CuentaAhorro.txt";
    private final ArchivoCliente archivoCliente = new ArchivoCliente();

    // Estados del registro
    private static final char ACTIVO = 'A';
    private static final char ELIMINADO = 'D';

    // Tamaños de los campos
    private static final int TAM_REGISTRO_ESTADO = 1;
    private static final int TAM_CONSECUTIVO = 6;
    private static final int TAM_NUM_CUENTA = 12;
    private static final int TAM_TIPO_MONEDA = 1;
    private static final int TAM_FECHA = 13;
    private static final int TAM_CEDULA = 9;
    private static final int TAM_ESTADO_CUENTA = 1;
    private static final int TAM_SALDO = 12;
    private static final int TAM_TASA = 8;

    // Tamaño total del registro
    private static final int TAM_REGISTRO = TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO + TAM_NUM_CUENTA + TAM_TIPO_MONEDA + TAM_FECHA + TAM_CEDULA + TAM_ESTADO_CUENTA + TAM_SALDO + TAM_TASA;

    // Registrar una cuenta de ahorro
    public boolean registrar(CuentaAhorro cuenta) {

        if (cuenta == null || cuenta.getCliente() == null || existe(cuenta.getNumCuenta()) || archivoCliente.buscar(cuenta.getCliente().getCedula()) == null) {
            return false;
        }

        try {
            String registro = ACTIVO
                    + ArchivoUtil.completarCeros(cuenta.getConsecutivo(), TAM_CONSECUTIVO)
                    + ArchivoUtil.completar(cuenta.getNumCuenta(), TAM_NUM_CUENTA)
                    + cuenta.getTipoMoneda()
                    + ArchivoUtil.completar(String.valueOf(cuenta.getFechaApertura().getTime()),TAM_FECHA)
                    + ArchivoUtil.completar(cuenta.getCliente().getCedula(), TAM_CEDULA)
                    + cuenta.getEstado()
                    + ArchivoUtil.completar(String.valueOf(cuenta.getSaldo()), TAM_SALDO)
                    + ArchivoUtil.completar(String.valueOf(cuenta.getTasaInteres()), TAM_TASA);

            ArchivoUtil.agregar(archivo, registro);
            return true;
        } catch (IOException | IllegalArgumentException e) {
            return false;
        }
    }

    // Verificar si existe una cuenta activa por número
    public boolean existe(String numeroCuenta) {
        return buscarPorNumeroCuenta(numeroCuenta) != null;
    }

    // Buscar una cuenta por número
    public CuentaAhorro buscarPorNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null) {
            return null;
        }

        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            for (String registro : registros) {
                if (registro.charAt(0) == ACTIVO) {
                    String numCuenta = ArchivoUtil.decodificar(registro.substring(TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO, TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO + TAM_NUM_CUENTA));

                    if (numCuenta.equals(numeroCuenta)) {
                        return reconstruirCuenta(registro);
                    }
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            return null;
        }

        return null;
    }

    // Buscar las cuentas activas de un cliente por cédula
    public CuentaAhorro[] buscar(String cedula) {
        CuentaAhorro[] temporal = new CuentaAhorro[100];
        int contador = 0;
        if (cedula == null) {
            return new CuentaAhorro[0];
        }

        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            for (String registro : registros) {
                if (registro.charAt(0) == ACTIVO && contador < temporal.length) {
                    String datoCedula = ArchivoUtil.decodificar(
                            registro.substring(TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO + TAM_NUM_CUENTA + TAM_TIPO_MONEDA + TAM_FECHA, TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO + TAM_NUM_CUENTA + TAM_TIPO_MONEDA + TAM_FECHA + TAM_CEDULA));

                    if (datoCedula.equals(cedula)) {
                        CuentaAhorro cuenta = reconstruirCuenta(registro);
                        if (cuenta != null) {
                            temporal[contador++] = cuenta;
                        }
                    }
                }
            }

        } catch (IOException | IllegalArgumentException e) {
            return new CuentaAhorro[0];
        }

        CuentaAhorro[] resultado = new CuentaAhorro[contador];
        for (int i = 0; i < contador; i++) {
            resultado[i] = temporal[i];
        }
        return resultado;
    }

    // Consultar todas las cuentas activas
    public CuentaAhorro[] consultarTodos() {
        CuentaAhorro[] temporal = new CuentaAhorro[100];
        int contador = 0;

        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            for (String registro : registros) {
                if (registro.charAt(0) == ACTIVO && contador < temporal.length) {
                    CuentaAhorro cuenta = reconstruirCuenta(registro);
                    if (cuenta != null) {
                        temporal[contador++] = cuenta;
                    }
                }
            }

        } catch (IOException | IllegalArgumentException e) {
            return new CuentaAhorro[0];
        }

        CuentaAhorro[] resultado = new CuentaAhorro[contador];
        for (int i = 0; i < contador; i++) {
            resultado[i] = temporal[i];
        }
        return resultado;
    }

    // Actualizar una cuenta
    public boolean actualizar(CuentaAhorro cuenta) {

        if (cuenta == null) {
            return false;
        }

        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            boolean encontrado = false;

            for (int i = 0; i < registros.length; i++) {
                String registro = registros[i];
                
                if (registro.charAt(0) == ACTIVO) {
                    String numCuenta = ArchivoUtil.decodificar(registro.substring(TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO, TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO + TAM_NUM_CUENTA));

                    if (numCuenta.equals(cuenta.getNumCuenta())) {
                        registros[i] = registro.substring(0, TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO + TAM_NUM_CUENTA + TAM_TIPO_MONEDA + TAM_FECHA + TAM_CEDULA) + cuenta.getEstado() 
                                + ArchivoUtil.completar(String.valueOf(cuenta.getSaldo()),TAM_SALDO) + ArchivoUtil.completar(String.valueOf(cuenta.getTasaInteres()),TAM_TASA);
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

    // Borrado lógico de una cuenta
    public boolean eliminar(String numeroCuenta) {
        if (numeroCuenta == null) {
            return false;
        }

        try {
            String[] registros = ArchivoUtil.leer(archivo, TAM_REGISTRO);
            for (int i = 0; i < registros.length; i++) {
                String registro = registros[i];
                if (registro.charAt(0) == ACTIVO) {
                    String numCuenta = ArchivoUtil.decodificar(registro.substring(TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO, TAM_REGISTRO_ESTADO + TAM_CONSECUTIVO + TAM_NUM_CUENTA));

                    if (numCuenta.equals(numeroCuenta)) {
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

    // Reconstruir un objeto CuentaAhorro desde un registro
    private CuentaAhorro reconstruirCuenta(String registro) {

        try {
            int inicioConsecutivo = TAM_REGISTRO_ESTADO;
            int inicioNumCuenta = inicioConsecutivo + TAM_CONSECUTIVO;
            int inicioMoneda = inicioNumCuenta + TAM_NUM_CUENTA;
            int inicioFecha = inicioMoneda + TAM_TIPO_MONEDA;
            int inicioCedula = inicioFecha + TAM_FECHA;
            int inicioEstadoCuenta = inicioCedula + TAM_CEDULA;
            int inicioSaldo = inicioEstadoCuenta + TAM_ESTADO_CUENTA;
            int inicioTasa = inicioSaldo + TAM_SALDO;

            int consecutivo = Integer.parseInt(
                    registro.substring(inicioConsecutivo, inicioConsecutivo + TAM_CONSECUTIVO).trim());

            String numCuenta = ArchivoUtil.decodificar(registro.substring(inicioNumCuenta, inicioNumCuenta + TAM_NUM_CUENTA));
            char tipoMoneda = registro.charAt(inicioMoneda);
            Date fecha = new Date(Long.parseLong(registro.substring(inicioFecha, inicioFecha + TAM_FECHA).trim()));
            String cedula = ArchivoUtil.decodificar(registro.substring(inicioCedula, inicioCedula + TAM_CEDULA));
            char estadoCuenta = registro.charAt(inicioEstadoCuenta);
            float saldo = Float.parseFloat(registro.substring(inicioSaldo, inicioSaldo + TAM_SALDO).trim());
            float tasa = Float.parseFloat(registro.substring(inicioTasa, inicioTasa + TAM_TASA).trim());
            Cliente cliente = archivoCliente.buscar(cedula);

            if (cliente == null) {
                return null;
            }
            return new CuentaAhorro(
                    consecutivo, numCuenta, saldo, tasa,
                    estadoCuenta, tipoMoneda, fecha, cliente);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
