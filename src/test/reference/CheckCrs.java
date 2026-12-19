import ch.so.agi.crs.CrsCatalog;
import ch.so.agi.crs.GeoKeys;
import java.util.OptionalInt;
import java.nio.file.Files;
import java.nio.file.Path;

/** External consumer of the library JAR using GDAL-generated WKT. */
public class CheckCrs {
    public static void main(String[] args) throws Exception {
        var catalog = CrsCatalog.load();
        var keys = GeoKeys.projected(2056, OptionalInt.of(5728));
        var lv95 = Files.readString(Path.of(args[0], "2056.wkt1"));
        var ln02 = Files.readString(Path.of(args[0], "5728.wkt1"));
        var compared = catalog.compare(keys, "COMPD_CS[\"LV95 + LN02\"," + lv95 + "," + ln02 + "]");
        if (compared.horizontal() != CrsCatalog.Compatibility.MATCH
                || compared.vertical() != CrsCatalog.Compatibility.MATCH || !compared.bothVerticalDeclared()) {
            throw new AssertionError(compared);
        }
        for (int code : new int[]{2056, 21781, 4326, 3857, 25832, 5728, 5729}) {
            for (String format : new String[]{"wkt1", "wkt2_2019"}) {
                var file = Path.of(args[0], code + "." + format);
                var crs = catalog.identify(Files.readString(file));
                boolean height = code == 5728 || code == 5729;
                if ((height ? crs.vertical() : crs.horizontal()).orElseThrow().epsg() != code
                        || crs.verticalDeclared() != height) {
                    throw new AssertionError(file);
                }
            }
        }
    }
}
