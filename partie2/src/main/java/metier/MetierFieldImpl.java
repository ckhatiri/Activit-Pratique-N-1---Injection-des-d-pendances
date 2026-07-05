package metier;

import annotations.Component;
import annotations.InjectField;
import dao.IDao;

/**
 * Démonstration de l'injection par FIELD (accès direct à l'attribut).
 */
@Component(id = "metierField")
public class MetierFieldImpl implements IMetier {

    @InjectField(ref = "dao")
    private IDao dao;

    @Override
    public double calcul() {
        return dao.getData() * 2;
    }
}
