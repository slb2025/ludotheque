package fr.eni.ludotheque.dal;


import fr.eni.ludotheque.bo.Adresse;
import fr.eni.ludotheque.bo.Client;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ClientsRepositoryTest {
    @Autowired
    private ClientsRepository clientsRepository;

    @Test
    @DisplayName("Ajout d'un client en DB - cas passant")
    @Transactional
    void ajoutClientEtAdresse() {
        //AAA
        //Arrange
        Client client = new Client("Stiller", "Ben", "ben.stiller@eni.fr");
        client.setNoTelephone("0101010101");
        Adresse adresse = new Adresse ("30 rue Jarkarta", "555", "Indonésie");

        //Act
        client.setAdresse(adresse);
        Client clientBDD = clientsRepository.save(client);

        //Assert
        assertNotNull(clientBDD);
        assertNotNull(clientBDD.getNoClient());
        assertEquals(client.getNom(), clientBDD.getNom());
        assertEquals("Ben", clientBDD.getPrenom());
        assertEquals("ben.stiller@eni.fr", clientBDD.getEmail());
        assertEquals("0101010101", clientBDD.getNoTelephone());
        assertNotNull(clientBDD.getAdresse().getNoAdresse());
        assertEquals(adresse, clientBDD.getAdresse());

    }
}
