package ch.so.agi.crs;

import static ch.so.agi.crs.CrsCatalog.Compatibility.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.OptionalInt;
import org.junit.jupiter.api.Test;

class GeoKeysTest {
    @Test
    void preservesLasParametersAndOwnsItsArrays() throws IOException {
        short[] directory = {1, 1, 0, 4, 3072, 0, 1, 2056, 1024, 0, 1, 1,
                1026, (short) 34737, 15, 0, 2062, (short) 34736, 3, 0};
        double[] shift = {674.374, 15.056, 405.346};
        var keys = GeoKeys.of(directory, shift, "CH1903+ / LV95|");
        directory[7] = 21781;
        shift[0] = -1;
        keys.parameterValues()[0] = 0;
        keys.sortedDirectoryValues()[0] = 0;
        var sorted = keys.sortedDirectoryValues();
        assertEquals(1024, sorted[4]);
        var copy = GeoKeys.of(sorted, keys.parameterValues(), keys.asciiValues());
        assertEquals("CH1903+ / LV95", copy.text(1026).orElseThrow());
        assertEquals(MATCH, CrsCatalog.load().compare(copy, CrsCatalogTest.LV95).horizontal());
        assertThrows(IOException.class, () -> GeoKeys.of(sorted, new double[2], copy.asciiValues()));
        assertThrows(IOException.class, () -> GeoKeys.of(sorted, shift, ""));
        sorted[8] = 1024;
        assertThrows(IOException.class, () -> GeoKeys.of(sorted, shift, copy.asciiValues()));
    }

    @Test
    void distinguishesMissingUnknownAndDifferentHeights() throws IOException {
        var catalog = CrsCatalog.load();
        var lv95 = catalog.identify(GeoKeys.projected(2056, OptionalInt.of(5728)));
        assertEquals("metre", lv95.vertical().orElseThrow().unit());
        assertTrue(lv95.wkt().isEmpty());
        var noHeight = lv95.compare(catalog.identify(CrsCatalogTest.LV95));
        assertEquals(new CrsCatalog.Comparison(MATCH, UNKNOWN, false), noHeight);
        for (int code : new int[]{5728, 5729, 5773, 32766}) {
            var other = catalog.identify(GeoKeys.projected(2056, OptionalInt.of(code)));
            assertTrue(other.verticalDeclared());
            assertEquals(new CrsCatalog.Comparison(MATCH,
                    code == 5728 ? MATCH : code == 5729 ? DIFFERENT : UNKNOWN, true), lv95.compare(other));
        }
        assertTrue(catalog.identify(GeoKeys.projected(32632, OptionalInt.empty())).horizontal().isEmpty());
        var wgs84 = GeoKeys.geographic(4326, OptionalInt.empty());
        assertEquals(4326, wgs84.shortValue(2048).orElseThrow());
        assertEquals(CrsCatalog.Kind.GEOGRAPHIC, catalog.identify(wgs84).horizontal().orElseThrow().kind());
        assertEquals(DIFFERENT, lv95.compare(catalog.identify(wgs84)).horizontal());
        assertThrows(IllegalArgumentException.class, () -> GeoKeys.geographic(32767, OptionalInt.empty()));
        var contradictory = GeoKeys.of(new short[]{1, 1, 1, 3, 1024, 0, 1, 2,
                2048, 0, 1, 4326, 3076, 0, 1, 9001}, new double[0], "");
        assertTrue(catalog.identify(contradictory).horizontal().isEmpty());
    }

    @Test
    void onlyToleratesRoundingAtTheLv95ProjectionCentre() throws IOException {
        var catalog = CrsCatalog.load();
        double latitude = 46.952405555555565;
        for (int distance : new int[]{-9, -8, 8, 9}) {
            var wkt = CrsCatalogTest.LV95.replace(Double.toString(latitude),
                    Double.toString(latitude + distance * Math.ulp(latitude)));
            assertEquals(Math.abs(distance) <= 8, catalog.identify(wkt).horizontal().isPresent());
        }
        assertTrue(catalog.identify(CrsCatalogTest.LV95.replace("2600000", "2600000.000000001"))
                .horizontal().isEmpty());
    }
}
