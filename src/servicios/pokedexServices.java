package servicios;

import config.HibernateConfig;
import entidades.pokedex;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class pokedexServices {

    public void insertarEntrada(String nome, double peso, String misc) {

        try (Session ses = HibernateConfig.getSessionFactory().openSession()) {
            Transaction tx = ses.beginTransaction();

            pokedex poke = new pokedex(nome, peso, misc);
            ses.save(poke);
            tx.commit();


        }


    }


}
