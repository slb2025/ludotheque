package fr.eni.ludotheque.dto;

// Classe immuable avec record (fourni g&s, hashcode, toString > pas besoin de Lombok)
public record ClientDto(
        String nom,
        String prenom,
        String email,
        String noTelephone,
        String rue,
        String codePostal,
        String ville)
{

}
