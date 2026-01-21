package lorenzo.pellegrini;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import lorenzo.pellegrini.DAO.EventoDAO;
import lorenzo.pellegrini.entities.Evento;
import lorenzo.pellegrini.entities.TipoEvento;

import java.time.LocalDate;

public class Application {
    public static EntityManagerFactory emf = Persistence.createEntityManagerFactory("esercizio20gennaiopu");

    public static void main(String[] args) {
        System.out.println("Hello World!");
        EntityManager entityManager = emf.createEntityManager();
        Evento olimpiadi = new Evento();
        olimpiadi.setTitolo("Olimpiadi 2025");
        olimpiadi.setDescrizione("Giochi olimpici di Milano");
        olimpiadi.setTipoevento(TipoEvento.PUBBLICO);
        olimpiadi.setNumeromaxpartecipanti(10000);
        olimpiadi.setDataevento(LocalDate.of(2025, 1, 24));


        EventoDAO apertura = new EventoDAO();


        apertura.save(olimpiadi);

        entityManager.close();
        emf.close();
    }
}
