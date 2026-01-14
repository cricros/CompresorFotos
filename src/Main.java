import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("INICIANDO...");
        // 1 declaro mi path donde estan mis fotos:
        String pathPhotos = "C:\\Users\\Cristian Andres\\Desktop\\fotos que puede que suba\\fotos que voy a subir\\10-01-2026";

        // 2 leer fotos
        // llamo a mi constructor de mi clase
        ReadPhotos readPhotos = new ReadPhotos(pathPhotos);
        List<PhotoMeta> fotos = readPhotos.readPhotos();

        // 3 agrupar en lotes de menos de un 1gb
        List<List<PhotoMeta>> lotes = Batcher.groupIntoBatches(fotos, 524_288_000L); // 1GB en bytes

        // 4 comenzamos compresiones
        Compresor compresor = new Compresor();

        // 5 asincrono
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // mi variable para mi nombre
        int contador = 1;

        for(List<PhotoMeta> lote : lotes){
            String nombreZip = "lote_" + contador;
            contador++;

            executor.submit( () -> {
                File zip =  compresor.compressBatch(lote, nombreZip);
                System.out.println("Generando..." + zip.getAbsolutePath());
            });
        }

        // cerrando asincronia
        executor.shutdown();
        try {
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println("Proceso completado.");
    }
}