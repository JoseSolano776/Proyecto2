package Data;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;

public class ArchivoUtil {

    private static final String CARPETA = "Data";

    public static String codificar(String texto) {
        return texto == null ? "" : texto.replace("\t", " ")
                .replace("\n", " ");
    }

    public static String decodificar(String texto) {
        return texto == null ? "" : texto.trim();
    }

    // Completar un campo hasta alcanzar su tamaño fijo
    public static String completar(String texto, int longitud) {
        texto = codificar(texto);

        if (texto.length() > longitud) {
            throw new IllegalArgumentException("El dato excede el tamaño permitido");
        }

        return texto + " ".repeat(longitud - texto.length());
    }

    // Completar un número con ceros a la izquierda
    public static String completarCeros(int numero, int longitud) {
        String texto = String.valueOf(numero);

        if (texto.length() > longitud) {
            throw new IllegalArgumentException("El número excede el tamaño permitido");
        }

        return "0".repeat(longitud - texto.length()) + texto;
    }

    // Leer registros de tamaño fijo
    public static String[] leer(String nombreArchivo, int longitudRegistro) throws IOException {

        File archivo = obtenerArchivo(nombreArchivo);
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            int cantidad = (int) (raf.length() / (longitudRegistro + 1));
            String[] registros = new String[cantidad];
            
            for (int i = 0; i < cantidad; i++) {
                byte[] bytes = new byte[longitudRegistro];
                raf.readFully(bytes);
                registros[i] = new String(bytes, StandardCharsets.ISO_8859_1);
                // Consumir el salto de línea
                raf.readByte();
            }
            return registros;
        }
    }

    // Agregar un registro al final del archivo
    public static void agregar(String nombreArchivo, String registro) throws IOException {
        File archivo = obtenerArchivo(nombreArchivo);
        
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            raf.seek(raf.length());
            raf.write(registro.getBytes(StandardCharsets.ISO_8859_1));
            raf.writeByte('\n');
        }
    }

    // Reescribir el archivo con los registros recibidos
    public static void reescribir(String nombreArchivo, String[] registros) throws IOException {
        File archivo = obtenerArchivo(nombreArchivo);

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            raf.setLength(0);
            if (registros != null) {
                for (String registro : registros) {
                    if (registro != null) {
                        raf.write(registro.getBytes(StandardCharsets.ISO_8859_1));
                        raf.writeByte('\n');
                    }
                }
            }
        }
    }

    // Obtener o crear el archivo
    private static File obtenerArchivo(String nombreArchivo) throws IOException {
        File carpeta = new File(CARPETA);

        if (!carpeta.exists() && !carpeta.mkdirs()) {
            throw new IOException("No se pudo crear la carpeta Data");
        }

        File archivo = new File(carpeta, nombreArchivo);
        if (!archivo.exists() && !archivo.createNewFile()) {
            throw new IOException("No se pudo crear el archivo");
        }
        return archivo;
    }
}
