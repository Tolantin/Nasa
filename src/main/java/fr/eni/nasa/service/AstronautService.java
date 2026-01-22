package fr.eni.nasa.service;

import fr.eni.nasa.bo.Astronaut;

import java.util.List;

public interface AstronautService {

    void createAstronaut(Astronaut astronaut);

    List<Astronaut> readAll();

    Astronaut readById(long id);

    void updateAstronaut(Astronaut astronaut);

    void deleteAstronaut(long id);
}
