package presentation;

import metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * 5.c - Injection avec le Framework Spring - Version Annotations
 * (@Repository, @Service, @Autowired + component-scan)
 */
public class TestSpringAnnotation {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config-annotation.xml");
        IMetier metier = (IMetier) context.getBean("metier");
        System.out.println("[Spring Annotations] Résultat = " + metier.calcul());
    }
}
