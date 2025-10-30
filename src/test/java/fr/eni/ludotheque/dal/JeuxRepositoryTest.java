package fr.eni.ludotheque.dal;

import fr.eni.ludotheque.bo.Genre;
import fr.eni.ludotheque.bo.Jeu;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
public class JeuxRepositoryTest {
    @Autowired
    private JeuxRepository jeuxRepository;

    @Test
    @DisplayName("Test création d'un jeu en DB - cas passant")
    @Transactional

    public void AjoutJeuAvecGenreExistant() {
        // Arrange
        Jeu jeu = new Jeu("SkyJo", "refSkyJo", 5.6f );
        jeu.setAgeMin(8);
        jeu.setDescription("Descr skyjo");
        jeu.addGenre(new Genre(1, "Stratégie"));
        jeu.addGenre(new Genre(2, "Famille"));

        // Act
        Jeu jeuActual = jeuxRepository.save(jeu);

        // Assert
        Jeu jeuBD = jeuxRepository.findById(jeuActual.getNoJeu()).orElse(null);
        assertThat(jeuBD).isNotNull();
        assertThat(jeuBD.getNoJeu()).isNotNull  ();
        assertThat(jeuBD.getTitre()).isEqualTo(jeu.getTitre());
        assertThat(jeuBD.getDescription()).isEqualTo(jeu.getDescription());
        assertThat(jeuBD.getAgeMin()).isEqualTo(jeu.getAgeMin());
        assertThat(jeuBD.getGenres()).hasSize(2);
        assertThat(jeuBD.getReference()).isEqualTo(jeu.getReference());

    }

}
