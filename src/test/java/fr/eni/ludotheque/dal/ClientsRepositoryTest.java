package fr.eni.ludotheque.dal;


import fr.eni.ludotheque.bo.Adresse;
import fr.eni.ludotheque.bo.Client;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ClientsRepositoryTest {
    @Autowired
    private ClientsRepository clientsRepository;

    @Test
    @DisplayName("Ajout d'un client en DB - cas passant")
    //@Transactional
    void ajoutClientEtAdresse() {
        //AAA
        //Arrange
        Client client = new Client("bob", "dupont", "bob.dupont@eni.fr");
        client.setNoTelephone("0123456789");
        Adresse adresse = new Adresse ("30 rue Jarkarta", 555, "Indonésie");

        client.setAdresse(adresse);
        adresse.setClient(client);
        //Act
        Client newClient = clientsRepository.save(client);

        //Assert
        assertNotNull(newClient);
        assertNotNull(newClient.getNoClient());
        assertEquals(client.getNom(), newClient.getNom());
        clientsRepository.flush();

        Optional<Client> searchClientOpt = clientsRepository.findById(newClient.getNoClient());

        assertTrue(searchClientOpt.isPresent());

        assertEquals(client, searchClientOpt.get());

    }
}
