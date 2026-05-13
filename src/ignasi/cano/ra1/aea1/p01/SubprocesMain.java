package ignasi.cano.ra1.aea1.p01;

import java.io.File;
import java.util.Scanner;

// Programa per crear un fitxer usant subprocesos
public class SubprocesMain {

    public static void main(String[] args) {
        System.out.println("=== Creacio d'arxiu (PSP RA1) ===");

        // Demanem dades a l'usuari
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Introduce el texto: ");
            String texto = scanner.nextLine();

            System.out.print("Introduce el nombre del archivo: ");
            String rutaArchivo = scanner.nextLine();

            File fitxerDesti = new File(rutaArchivo);
            
            // Cridem al subproces
            int exitValue = ejecutarSubproceso(texto, fitxerDesti);

            // Mostrem el resultat
            if (exitValue == 0) {
                System.out.println("\nSubproceso OK!");
                System.out.println("Archivo en: " + fitxerDesti.getAbsolutePath());
            } else {
                System.out.println("\nError en el subproceso. Codigo: " + exitValue);
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    // Metode per executar la comanda
    private static int ejecutarSubproceso(String texto, File fitxerDesti) throws Exception {
        // Detectem si es Windows o Linux
        boolean isWindows = System.getProperty("os.name").toLowerCase().contains("win");
        ProcessBuilder pb;

        if (isWindows) {
            // Comanda per Windows
            pb = new ProcessBuilder("cmd.exe", "/c", "echo " + texto);
        } else {
            // Comanda per Linux
            pb = new ProcessBuilder("echo", texto);
        }

        // Redireccionem la sortida al fitxer
        pb.redirectOutput(ProcessBuilder.Redirect.to(fitxerDesti));
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);

        // Iniciem i esperem
        Process p = pb.start();
        return p.waitFor();
    }
}
