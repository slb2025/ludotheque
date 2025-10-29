package fr.eni.ludotheque.bo;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@RequiredArgsConstructor
@Entity

public class Jeu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    @NonNull private String reference;

    @Column(nullable = false, length = 100)
    @NonNull private String titre;

    @Column
    private Integer age_min;

    @Column(nullable = false, length = 100)
    @NonNull  private String description;

    @Column
    private Integer duree_moyenne;

    @Column(nullable = false, precision = 10, scale = 2)
    @NonNull private BigDecimal tarif_jour;

    @ManyToOne
    @JoinColumn(name = "id_genre", nullable = false)
    private Genre genre;

}
