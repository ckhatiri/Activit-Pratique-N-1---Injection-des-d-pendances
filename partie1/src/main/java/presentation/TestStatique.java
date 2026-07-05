package presentation;

import dao.DaoImpl;
import dao.IDao;
import metier.IMetier;
import metier.MetierImpl;

/**
 * 5.a - Injection par instanciation STATIQUE
 * Le couplage est décidé au moment de la compilation (dans le code source).
 */
public class TestStatique {
    public static void main(String[] args) {
        IDao dao = new DaoImpl();
        IMetier metier = new MetierImpl(dao);
        System.out.println("[Statique] Résultat = " + metier.calcul());
    }
}
