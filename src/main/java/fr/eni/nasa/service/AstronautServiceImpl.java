package fr.eni.nasa.service;

import fr.eni.nasa.bo.Astronaut;
import fr.eni.nasa.repository.AstronautDao;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AstronautServiceImpl implements AstronautService {

    // Service = couche "métier" (ici très simple) :
    // on délègue au DAO qui exécute les requêtes SQL.
    AstronautDao astronautDao;

    public AstronautServiceImpl(AstronautDao astronautDao) {
        this.astronautDao = astronautDao;
    }

    @Override
    public void createAstronaut(Astronaut astronaut) {
        // Créer un astronaute en base
        astronautDao.createAstronaut(astronaut);
    }

    @Override
    public List<Astronaut> readAll() {
        // Récupérer la liste complète
        return astronautDao.readAll();
    }

    @Override
    public Astronaut readById(long id) {
        // Récupérer un astronaute par son id
        return astronautDao.readById(id);
    }

    @Override
    public void updateAstronaut(Astronaut astronaut) {
        // Mettre à jour un astronaute
        astronautDao.updateAstronaut(astronaut);
    }

    @Override
    public void deleteAstronaut(long id) {
        // Supprimer un astronaute
        astronautDao.deleteAstronaut(id);
    }
}
