package lorenzo.pellegrini;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Application {
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("esercizio20gennaiopu");

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
