package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class ReportPrinterXmlTest {

    private final List<Station> stations = List.of(
            new Station("Речица", StationType.FREIGHT, 8),
            new Station("Гомель-Пассажирский", StationType.PASSENGER, 4)
    );

    @Test
    void xmlFormat() {
        String xml = new ReportPrinter().print(stations, "xml");

        assertEquals(
                "<stations>\n" +
                        "  <station name=\"Речица\" type=\"FREIGHT\" tracks=\"8\"/>\n" +
                        "  <station name=\"Гомель-Пассажирский\" type=\"PASSENGER\" tracks=\"4\"/>\n" +
                        "</stations>\n",
                xml
        );
    }
}