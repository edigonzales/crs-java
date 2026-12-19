import ch.so.agi.crs.CrsCatalog;
import java.nio.file.Files;
import java.nio.file.Path;

/** External consumer of the library JAR using GDAL-generated WKT. */
public class CheckCrs {
    public static void main(String[] args) throws Exception {
        var catalog = CrsCatalog.load();
        for (int code : new int[]{2056, 21781, 4326, 3857, 25832, 5728, 5729}) {
            for (String format : new String[]{"wkt1", "wkt2_2019"}) {
                var file = Path.of(args[0], code + "." + format);
                var crs = catalog.identify(Files.readString(file));
                boolean height = code == 5728 || code == 5729;
                if ((height ? crs.verticalEpsg() : crs.horizontalEpsg()).orElse(0) != code
                        || crs.verticalDeclared() != height) {
                    throw new AssertionError(file);
                }
            }
        }
    }
}
