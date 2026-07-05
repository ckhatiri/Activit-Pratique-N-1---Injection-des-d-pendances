package presentation;

import dao.IDao;
import metier.IMetier;

import java.io.FileReader;
import java.util.Scanner;

/**
 * 5.b - Injection par instanciation DYNAMIQUE (réflexivité Java)
 * Le nom des classes est lu dans un fichier texte, donc plus besoin
 * de recompiler pour changer l'implémentation utilisée.
 */
public class TestDynamique {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new FileReader("src/main/resources/config.txt"));

        String daoClassName = sc.nextLine();
        String metierClassName = sc.nextLine();
        sc.close();

        // Chargement dynamique de la classe DAO
        Class<?> cDao = Class.forName(daoClassName);
        IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();

        // Chargement dynamique de la classe Metier
        Class<?> cMetier = Class.forName(metierClassName);
        IMetier metier = (IMetier) cMetier.getDeclaredConstructor().newInstance();

        // Injection par setter via réflexivité
        cMetier.getDeclaredMethod("setDao", IDao.class).invoke(metier, dao);

        System.out.println("[Dynamique] Résultat = " + metier.calcul());
    }
}
