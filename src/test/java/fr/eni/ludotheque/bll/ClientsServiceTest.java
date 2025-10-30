package fr.eni.ludotheque.bll;

import fr.eni.ludotheque.bo.Adresse;
import fr.eni.ludotheque.bo.Client;
import fr.eni.ludotheque.dal.ClientsRepository;
import fr.eni.ludotheque.dto.ClientDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
public class ClientsServiceTest {
    @Autowired
    private ClientsService clientsService;

    //Simulation d'accès à la couche de données
    @MockitoBean
    private ClientsRepository clientsRepository;

    @Test
    @DisplayName("Test de l'ajout d'un client cas positif")
    public void testAjouterClientEtAdresseCasPositif() {
        //Arrange
        ClientDto clientDto = new ClientDto(
                "nom1",
                "p1",
                "p1.nom1@eni.fr",
                "0100000000",
                "rue1",
                "44200",
                "Rezé");
        Client fauxClient = new Client();
        BeanUtils.copyProperties(clientDto, fauxClient);
        fauxClient.setAdresse(new Adresse());
        BeanUtils.copyProperties(clientDto, fauxClient.getAdresse());
        fauxClient.setNoClient(123);
        fauxClient.getAdresse().setNoAdresse(456);
        when(clientsRepository.save(any(Client.class))).thenReturn(fauxClient);

        //Act
        Client newClient = clientsService.ajouterClient(clientDto);

        //Assert
        assertNotNull(newClient);
        assertNotNull(newClient.getNoClient());
        assertNotNull(newClient.getAdresse().getNoAdresse());
        assertEquals(456, newClient.getAdresse().getNoAdresse());
    }

    @Test
    @DisplayName("S2009 - Recherche de clients par début de nom (cas positif)")
    public void testTrouverClientsParDebutNomCasPositif() {
        // Arrange
        String debutNomRecherche = "Dur";

        // 1. Création des faux clients que le mock doit retourner
        Client c1 = new Client("Dupont", "Jean", "...");
        c1.setNoClient(10);
        Client c2 = new Client("Durand", "Marie", "...");
        c2.setNoClient(20);
        List<Client> clientsAttendus = Arrays.asList(c1, c2);

        // 2. Mock de la DAL : Quand findByNomStartsWith est appelée avec
        //    la chaîne, il retourne la liste préparée.
        when(clientsRepository.findByNomStartsWith(debutNomRecherche))
                .thenReturn(clientsAttendus);

        // Act
        List<Client> clientsTrouves = clientsService.trouverClientsParDebutNom(debutNomRecherche);

        // Assert
        // 1. On vérifie que la liste n'est pas nulle et contient la bonne taille
        assertNotNull(clientsTrouves);
        assertEquals(2, clientsTrouves.size(), "La liste devrait contenir 2 clients.");

        // 2. On vérifie que les données retournées sont bien celles du mock (test de la BLL)
        assertEquals("Dupont", clientsTrouves.get(0).getNom());
        assertEquals("Durand", clientsTrouves.get(1).getNom());
    }

    // Un test pour le cas où aucun client n'est trouvé serait aussi une bonne pratique !

    @Test
    @DisplayName("S2010 - Modification d'un client (Cas Client Non Trouvé)")
    public void testModifierClientNonTrouve() {
        // ARRANGE
        Integer idInexistant = 99999;
        ClientDto clientModifieDto = new ClientDto("Nom", "P", "email@ex.fr", "000", "R", "C", "V");

        // ACT & ASSERT
        Assertions.assertThrows(RuntimeException.class, () -> {
            clientsService.modifierClient(idInexistant, clientModifieDto);
        }, "Une RuntimeException (Client non trouvé) était attendue.");
    }
}