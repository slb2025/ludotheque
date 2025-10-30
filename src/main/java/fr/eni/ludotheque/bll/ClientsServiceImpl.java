package fr.eni.ludotheque.bll;

import fr.eni.ludotheque.bo.Adresse;
import fr.eni.ludotheque.bo.Client;
import fr.eni.ludotheque.dal.ClientsRepository;
import fr.eni.ludotheque.dto.ClientDto;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientsServiceImpl implements ClientsService {
    private ClientsRepository clientsRepository;

    public ClientsServiceImpl(ClientsRepository clientsRepository) {
        this.clientsRepository = clientsRepository;
    }

    // Méthode S2008
    @Override
    public Client ajouterClient(ClientDto clientDto) {

        //Test : vérifier si données récupérées sont correctes
        Client client = new Client();

        // Bascule les éléments de clientDto automatiquement dans client
        BeanUtils.copyProperties(clientDto, client);
        Adresse adresse = new Adresse();
        BeanUtils.copyProperties(clientDto, adresse);
        client.setAdresse(adresse);

        Client newClient = clientsRepository.save(client);
        return newClient;
    }

    // Méthode S2009
    @Override
    public List<Client> trouverClientsParDebutNom(String debutNom) {
        return clientsRepository.findByNomStartsWith(debutNom);
    }

    // Méthode S2010
    @Transactional
    @Override
    public Client modifierClient(Integer noClient, ClientDto clientDto) {

        // 1. Chercher le client existant via Optional
        Optional<Client> optionalClient = clientsRepository.findById(noClient);

        if (!optionalClient.isPresent()) {
            // Si le client n'est pas trouvé, levez une exception standard.
            throw new RuntimeException("Client non trouvé pour l'ID " + noClient);
        }

        Client clientAModifier = optionalClient.get();

        // 2. Mettre à jour les champs du client
        BeanUtils.copyProperties(clientDto, clientAModifier, "noClient");

        // 3. Mettre à jour les champs de l'adresse liée
        Adresse adresseAModifier = clientAModifier.getAdresse();
        BeanUtils.copyProperties(clientDto, adresseAModifier, "noAdresse");

        // 4. Sauvegarder (update)
        return clientsRepository.save(clientAModifier);
    }

}
