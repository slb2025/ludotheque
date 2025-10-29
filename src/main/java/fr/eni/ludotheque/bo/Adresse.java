package fr.eni.ludotheque.bo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@RequiredArgsConstructor

public class Adresse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    private Integer noAdresse;

    @Column(nullable = false, length = 100)
    @NonNull private String rue;

    @Column(nullable = false)
    @NonNull private Integer codePostal;

    @Column(nullable = false, length = 100)
    @NonNull private String ville;

    @OneToOne(mappedBy = "adresse")
    private Client client;
}


