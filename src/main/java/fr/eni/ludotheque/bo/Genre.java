package fr.eni.ludotheque.bo;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@RequiredArgsConstructor
@Entity
@Table (name="GENRES")

public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull private Integer noGenre;

    @Column(nullable = false, length = 100)
    @NonNull
    private String libelle;
}
