package org.raa.learning;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.IOException;

public class Ejercicio6 {

    // -----------------------------------------------------------------------
    // 1. LA CLASE DIPUTADO (El objeto que pediste)
    // -----------------------------------------------------------------------
    public static class Diputado {
        private String nombreCompleto;
        private String formacion;

        public Diputado(String nombre, String apellidos, String formacion) {
            this.nombreCompleto = nombre + " " + apellidos;
            this.formacion = formacion;
        }

        @Override
        public String toString() {
            return "Diputado: " + nombreCompleto + " [" + formacion + "]";
        }
    }

    // -----------------------------------------------------------------------
    // 2. MÉTODO PRINCIPAL (Lectura y extracción)
    // -----------------------------------------------------------------------
    public static void main(String[] args) {
        System.out.print("" + leerDiputadosFromJson());
    }

    // Método auxiliar para buscar el valor de una clave ("clave": "valor")
    private static String extraerCampo(String texto, String clave) {
        // Busca: "clave" seguido de : seguido de "valor"
        Pattern p = Pattern.compile("\"" + clave + "\"\\s*:\\s*\"([^\"]+)\"");
        Matcher m = p.matcher(texto);
        if (m.find()) {
            return m.group(1);
        }
        return null;
    }

    private static List<Diputado> leerDiputadosFromJson(){
        // Ruta al archivo JSON (debe estar en la misma carpeta que este .java)
        String rutaArchivo = "diputados.json";

        List<Diputado> listaFinal = new ArrayList<>();

        try {
            // A. LEER EL ARCHIVO COMPLETO A UN STRING
            String contenidoJson = new String(Files.readAllBytes(Paths.get(rutaArchivo)));

            // B. EXTRAER DATOS CON EXPRESIONES REGULARES
            // 1. Separamos cada objeto JSON delimitado por llaves { ... }
            Pattern patronObjeto = Pattern.compile("\\{([^}]+)\\}");
            Matcher matcherObjeto = patronObjeto.matcher(contenidoJson);

            while (matcherObjeto.find()) {
                String datosBrutosDiputado = matcherObjeto.group(1);

                // 2. Extraemos los campos específicos de ese objeto
                String nombre = extraerCampo(datosBrutosDiputado, "nombre");
                String apellidos = extraerCampo(datosBrutosDiputado, "apellidos");
                String formacion = extraerCampo(datosBrutosDiputado, "formacion");

                // 3. Creamos el objeto Diputado y lo añadimos a la lista
                if (nombre != null && apellidos != null && formacion != null) {
                    listaFinal.add(new Diputado(nombre, apellidos, formacion));
                }
            }

            // C. COMPROBACIÓN (Imprimir la lista resultante)
            System.out.println("--- LISTA DE DIPUTADOS EXTRAÍDA ---");
            for (Diputado d : listaFinal) {
                System.out.println(d);
            }

        } catch (IOException e) {
            System.out.println("Error: No se encontró el archivo 'diputados.json'.");
        }
        return listaFinal;
    }
}