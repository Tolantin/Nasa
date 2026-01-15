package fr.eni.nasa.dal;

import fr.eni.nasa.bo.Astronaut;
import org.springframework.stereotype.Repository;

@Repository
public interface AstronautRepository {
//  fonction permettant d’insérer un Astronaute
    void create(Astronaut astronaut);

//  fonction qui permet d’afficher la liste des prénoms dans la console.
    void displayFirstname();

//  fonction qui affiche la moyenne des âges des astronautes dans la console.
    void displayAverage();
}
