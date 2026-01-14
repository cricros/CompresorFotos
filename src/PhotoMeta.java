import java.nio.file.Path;

public class PhotoMeta {
    // atributos
    private Path path;
    private long sizeBytes;

    // constructor
    public PhotoMeta(Path path, long sizeBytes){
        this.path = path;
        this.sizeBytes = sizeBytes;
    }

    // gettter
    public Path getPath() { return path; }
    public long getSizeBytes() { return sizeBytes; }
}
