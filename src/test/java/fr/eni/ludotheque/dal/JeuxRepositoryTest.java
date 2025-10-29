package fr.eni.ludotheque.dal;

import fr.eni.ludotheque.bo.Genre;
import fr.eni.ludotheque.bo.Jeu;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class JeuxRepositoryTest {
    @Autowired
    private JeuxRepository jeuxRepository;

    @Test
    @DisplayName("Test création d'un jeu en DB - cas passant")
    //@Transactional

    void AjoutJeuAvecGenreExistant() {
        // Arrange
        Genre strategyGenre = new Genre("Stratégie");
        Genre savedGenre = genresRepository.save(strategyGenre);

        Jeu jeu = new Jeu("1231231231231", "Caelus", "jeu de stratégie sur plateau", new BigDecimal(12.00), savedGenre);

        // Act
        Jeu newJeu = jeuxRepository.save(jeu);

        // Assert
        assertNotNull(newJeu);
        assertNotNull(newJeu.getId());
        assertEquals(jeu.getReference(), newJeu.getReference());
        jeuxRepository.flush();

        Optional<Jeu> searchJeuOpt = jeuxRepository.findById(newJeu.getId());

        assertTrue(searchJeuOpt.isPresent());

        assertEquals(jeu, searchJeuOpt.get());
    }

}
