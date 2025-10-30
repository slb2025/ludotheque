package fr.eni.ludotheque.bll;

import fr.eni.ludotheque.bo.Client;
import fr.eni.ludotheque.dto.ClientDto;
import jakarta.transaction.Transactional;

import java.util.List;

public interface ClientsService {

    Client ajouterClient(ClientDto c);

    // Nouvelle méthode S2009
    List<Client> trouverClientsParDebutNom(String debutNom);

    // Méthode S2010
    Client modifierClient(Integer noClient, ClientDto clientDto);
}
