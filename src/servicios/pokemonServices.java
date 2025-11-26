package servicios;

import config.HibernateConfig;
import entidades.adestrador;
import entidades.pokedex;
import entidades.pokemon;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.Date;

public class pokemonServices {

    public void insertarEntrada(String nome, Date nacemento, int entradaPokedex, int adestrador) {
        try (Session ses = HibernateConfig.getSessionFactory().openSession()) {
            Transaction tx = ses.beginTransaction();


            pokedex poke = ses.load(pokedex.class, entradaPokedex);
            adestrador ad = ses.load(adestrador.class, adestrador);

            if (poke != null && ad != null) {
                pokemon pokemon1 = new pokemon(nome, nacemento, entradaPokedex, adestrador);
                ses.save(pokemon1);
                System.out.println("POKEMON INSERTADO CORRECTAMENTE");
            } else {
                System.out.println("IMPOSIBLE INSERTAR POKEMON");
            }
            tx.commit();

        } catch (Exception e) {
            System.err.println("MENSAJE: " + e.getMessage());
        }


    }
}