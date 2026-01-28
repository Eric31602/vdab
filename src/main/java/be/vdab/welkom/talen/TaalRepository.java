package be.vdab.welkom.talen;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Component
public class TaalRepository {
    public List<Taal> findAll() {
        try(var regels = Files.lines(Path.of("/data/talen.csv"))) {
            return regels.map(regel -> regel.split(","))
                    .map(regelOnderdelen -> new Taal(regelOnderdelen[0], regelOnderdelen[1]))
                    .toList();

        } catch (IOException | ArrayIndexOutOfBoundsException | NumberFormatException ex) {
            throw new IllegalArgumentException("Verkeerde data", ex);
        }
    }
}
