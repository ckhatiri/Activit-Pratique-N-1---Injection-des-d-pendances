package presentation;

import core.MiniContainer;
import metier.IMetier;

/**
 * Teste le mini framework en mode annotations, avec les 3 types d'injection.
 */
public class TestMiniFrameworkAnnotations {
    public static void main(String[] args) throws Exception {
        MiniContainer container = new MiniContainer();
        container.loadFromAnnotations(
                "dao.DaoImpl",
                "metier.MetierFieldImpl",
                "metier.MetierSetterImpl",
                "metier.MetierConstructorImpl"
        );

        IMetier metierField = (IMetier) container.getBean("metierField");
        IMetier metierSetter = (IMetier) container.getBean("metierSetter");
        IMetier metierConstructor = (IMetier) container.getBean("metierConstructor");

        System.out.println("[Annotations - Field]       Résultat = " + metierField.calcul());
        System.out.println("[Annotations - Setter]      Résultat = " + metierSetter.calcul());
        System.out.println("[Annotations - Constructor] Résultat = " + metierConstructor.calcul());
    }
}
