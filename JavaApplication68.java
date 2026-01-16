package javaapplication68;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class JavaApplication68 {

    public static void main(String[] args) {

        //Ruta del archivo CSV
        String archivoCSV = "C:/Users/Miguel Arvayo/Downloads/codigos_postales_hmo.csv";
        //Varriable para almacenar cada linea 
        String linea;
        //Se usa para separar
        String separador = ",";

        //HashMap para almacenar codigo postal y numero de asentamientos
        HashMap<String, Integer> conteoCodigos = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivoCSV))) {

            //Leer linea por linea mietras existan
            while ((linea = br.readLine()) != null) {

                //Separar los datos por coma
                String[] datos = linea.split(separador);

                //Validar que la linea tenga al menos 2 columnas
                if (datos.length >= 2) {
                    String codigoPostal = datos[0].trim();

                    //Si el codigo postal ya existe, incrementar contador
                    if (conteoCodigos.containsKey(codigoPostal)) {
                        conteoCodigos.put(codigoPostal, conteoCodigos.get(codigoPostal) + 1);
                    } else {
                        //Si no existe, iniciar contador en 1
                        conteoCodigos.put(codigoPostal, 1);
                    }
                }
            }

            //Mostrar resultados
            System.out.println("RESULTADO DEL ANALISIS:");
            System.out.println("----------------------");

            for (Map.Entry<String, Integer> entrada : conteoCodigos.entrySet()) {
                System.out.println("Codigo postal: " + entrada.getKey() + " - Numero de asentamientos: " + entrada.getValue());
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
            e.printStackTrace();
        }
    }
}
