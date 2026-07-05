package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marque le constructeur à utiliser pour l'injection.
 * refs = liste des ids des beans à injecter, dans l'ordre des paramètres.
 */
@Target(ElementType.CONSTRUCTOR)
@Retention(RetentionPolicy.RUNTIME)
public @interface InjectConstructor {
    String[] refs();
}
