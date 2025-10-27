import Model.pokedex;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class funcionesPokedex {

    public static void main(String[] args) {
        funcionesPokedex fp = new funcionesPokedex();
        //    fp.crearPokedexObxecto("Greymon", 400.5, "Dinosaurio");
//        fp.crearPokedexObxecto("Bakemon",70.5,"Fantasma");
//        fp.crearPokedexObxecto("Baihumon",1500.5,"Foca");
//        fp.crearPokedexObxecto("Delumon",100.5,"pingüino");
//        fp.crearPokedexObxecto("Boutmon",150.2,"macaco");
//        fp.crearPokedexObxecto("Togemon",700.3,"cactus");
//        fp.crearPokedexObxecto("Buraimon",300.8,"samurai");
//        fp.crearPokedexObxecto("Cutemon",30.7,"conejo");
//        fp.crearPokedexObxecto("Angemon",500.2,"angel");
//        fp.crearPokedexObxecto("Garurumon",500.7,"lobo");
        fp.leerPokedex(1);
        fp.leerPokedex(2);
        fp.leerPokedex(3);
        fp.leerPokedex(4);
        fp.leerPokedex(5);
        fp.leerPokedex(6);
        fp.leerPokedex(7);
        fp.leerPokedex(8);
        fp.leerPokedex(9);
        fp.leerPokedex(10);
    }


    public void crearPokedexObxecto(String name, double peso, String misc) {
        try (Session ses = HibernateConfig.getSessionFactory().openSession()) {

            Transaction transaction = ses.beginTransaction();

            pokedex poke = new pokedex();

            poke.setNome(name);
            poke.setPeso(peso);
            poke.setMisc(misc);
            ses.save(poke);
            transaction.commit();


        } catch (Exception e) {
            System.err.println("ERROR TIPO: " + e.getMessage());
        }

    }

    public void crearPokedexQuery() {


    }

    public pokedex leerPokedex(int id) {

        try (Session ses = HibernateConfig.getSessionFactory().openSession()) {

            return ses.get(pokedex.class, id);
        } catch (Exception e) {
            System.err.println("ERROR DE CONEXION: " + e.getMessage());
            return null;
        }


    }

    public List<pokedex> leerPokedexToda() {
        List<pokedex> listaPokedex = null;
        try (Session ses = HibernateConfig.getSessionFactory().openSession()) {
            ses.beginTransaction();

            String hql = "FROM pokedex";
            listaPokedex = ses.createQuery(hql, pokedex.class).getResultList();
            ses.getTransaction().commit();


        } catch (Exception e) {
            System.err.println("Error al encontrar todos los Pokémon: " + e.getMessage());
        }
        return listaPokedex;
    }
}


