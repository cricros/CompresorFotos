import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.SortedMap;
import java.util.stream.Stream;


public class ReadPhotos {
    // declaro mis atributos
    private final String pathPhotos;

    // constructor
    public ReadPhotos(String pathPhotos){
        this.pathPhotos = pathPhotos;
    }

    // metodo que regresa los metadatos de mis fotos (calcula un maximo de un 1gb por compresion)
    public List<PhotoMeta> readPhotos(){

        System.out.println("LEYENDO FOTOS...");

        // se crea un arraylist para ir tener la lista de las fotos a comprimir
        List<PhotoMeta> photos = new ArrayList<>();
        File folder = new File(pathPhotos); // abro la carpeta de mis fotos
        File[] files = folder.listFiles(); // lista de mis fotos

        if(files != null){ // la carpeta no esta vacia!
            // iteramos
            Arrays.stream(files).forEach(file -> {
                if(file.isFile() && file.getName().contains(".ARW")){
                    long size = file.length(); // tamanio en bytes
                    photos.add(new PhotoMeta(file.toPath(), size));
                }
            });
        }

        return photos;
    }

}
