package be.vdab.welkom;

import be.vdab.welkom.landen.LandRepository;
import be.vdab.welkom.talen.TaalRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements CommandLineRunner {
    private final LandRepository repository;
    private final TaalRepository taalRepository;

    public MyRunner(LandRepository repository, @Qualifier("XML") TaalRepository taalRepository) {
        this.repository = repository;
        this.taalRepository = taalRepository;
    }

    @Override
    public void run(String... args) {
        try {
            repository.findAll().forEach(land -> IO.println(land.getNaam()));
            IO.println();
            taalRepository.findAll().forEach(taal -> IO.println(taal.getNaam()));
        } catch (IllegalArgumentException ex) {
            ex.printStackTrace(System.err);
        }
    }
}
