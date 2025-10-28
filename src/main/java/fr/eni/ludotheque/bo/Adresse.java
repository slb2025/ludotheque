package fr.eni.ludotheque.bo;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NonNull;

@Data
public class Adresse {
    @EqualsAndHashCode.Exclude
    private Integer noAdresse;
    @NonNull private String rue;
    @NonNull private Integer codePostal;
    @NonNull private String ville;
}


