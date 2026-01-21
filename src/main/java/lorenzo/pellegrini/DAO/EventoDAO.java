package lorenzo.pellegrini.DAO;

import jakarta.persistence.EntityManager;
import lorenzo.pellegrini.entities.Evento;

import static lorenzo.pellegrini.Application.emf;

public class EventoDAO {
    public void save(Evento newEvento) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(newEvento);
            em.getTransaction().commit();
            System.out.println("Evento salvato con successo!");
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("Errore nel salvataggio: " + e.getMessage());
        } finally {
            em.close();
        }

    }

    public Evento findByID(long EventoId) {
        return null;
    }

}
