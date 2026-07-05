package presentation;

import core.MiniContainer;
import metier.IMetier;

/**
 * Teste le mini framework en mode XML, avec les 3 types d'injection.
 */
public class TestMiniFrameworkXML {
    public static void main(String[] args) throws Exception {
        MiniContainer container = new MiniContainer();
        container.loadFromXML("src/main/resources/beans.xml");

        IMetier metierField = (IMetier) container.getBean("metierField");
        IMetier metierSetter = (IMetier) container.getBean("metierSetter");
        IMetier metierConstructor = (IMetier) container.getBean("metierConstructor");

        System.out.println("[XML - Field]       Résultat = " + metierField.calcul());
        System.out.println("[XML - Setter]      Résultat = " + metierSetter.calcul());
        System.out.println("[XML - Constructor] Résultat = " + metierConstructor.calcul());
    }
}
