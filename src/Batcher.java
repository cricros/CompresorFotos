import java.util.ArrayList;
import java.util.List;
import java.util.SortedMap;

public class Batcher {

    // Metodo estático para agrupar fotos en lotes de máximo 'maxBytes'
    public static List<List<PhotoMeta>> groupIntoBatches(List<PhotoMeta> fotos, long maxBytes) {
        System.out.println("INICIANDO PROCESO DE LOTES...");

        List<List<PhotoMeta>> lotes = new ArrayList<>();
        List<PhotoMeta> loteActual = new ArrayList<>();
        long acumulado = 0;

        for (PhotoMeta foto : fotos) {
            long size = foto.getSizeBytes();

            // Si agregar esta foto supera el límite, cerramos el lote actual
            if (acumulado + size > maxBytes) {
                lotes.add(loteActual);
                loteActual = new ArrayList<>();
                acumulado = 0;
            }

            // Agregamos la foto al lote actual
            loteActual.add(foto);
            acumulado += size;
        }

        // Agregar el último lote si no está vacío
        if (!loteActual.isEmpty()) {
            lotes.add(loteActual);
        }

        return lotes;
    }
}
