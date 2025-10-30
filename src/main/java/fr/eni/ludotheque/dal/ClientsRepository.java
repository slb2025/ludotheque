package fr.eni.ludotheque.dal;

import fr.eni.ludotheque.bo.Client;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientsRepository extends JpaRepository<Client, Integer> {

    List<Client> findByNomStartsWith(String nom, Limit limit);
    Client findByNoTelephone(String telephone);

    List<Client> findByNomStartsWith(String nom, Sort sort, Limit limit);

    List<Client> findByNomStartsWith(String nom);
}
