package fr.eni.ludotheque.bo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NonNull;

import java.util.UUID;

@Data
@Entity
public class Client {
    @Id
    // on met Integer qui est une primitive pour pouvoir gérer les Null
    // objectif de UUID : ne pas pouvoir supprimer le n° suivant
    @EqualsAndHashCode.Exclude
    private UUID noClient;
    @NonNull private String nom;
    @NonNull private String prenom;
    @NonNull private String email;
    private String noTelephone;
    @NonNull private String adresse;
}
