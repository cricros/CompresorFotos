import java.io.*;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Compresor {
    // path donde vamos a guardar
    private final String pathOutput = "C:\\Users\\Cristian Andres\\Desktop\\fotos que puede que suba\\fotos que voy a subir\\10-01-2026\\compresos";

    // creamos el constructo de mi clase
    public Compresor(){ }

    // dado que vamos a usar un constructor vacio, vamos a usar un getter para poder ocupar mi path
    public String getPathOutput(){
        return pathOutput;
    }

    // creamos el metodo para hacer la compresion
    public File compressBatch(List<PhotoMeta> bathPhotos, String bathName){

        System.out.println("INICIANDO PROCESO DE COMPRESION...");

        File zipFile = new File(pathOutput, bathName + ".zip"); // vamos a crear un nuevo archivo
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFile))) {
            byte[] buffer = new byte[4096];
            for(PhotoMeta photo : bathPhotos){
                Path photoPath = photo.getPath();
                File file = photoPath.toFile();
                try (FileInputStream fis = new FileInputStream(file)){
                    ZipEntry entry = new ZipEntry(file.getName());
                    zos.putNextEntry(entry);

                    int length;
                    while((length = fis.read(buffer)) > 0){
                        zos.write(buffer, 0, length);
                    }
                    zos.closeEntry();
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return zipFile;
    }
}
