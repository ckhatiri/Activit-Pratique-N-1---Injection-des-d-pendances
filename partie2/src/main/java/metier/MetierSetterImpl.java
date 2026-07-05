package metier;

import annotations.Component;
import annotations.InjectSetter;
import dao.IDao;

/**
 * Démonstration de l'injection par SETTER.
 */
@Component(id = "metierSetter")
public class MetierSetterImpl implements IMetier {

    private IDao dao;

    @InjectSetter(ref = "dao")
    public void setDao(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        return dao.getData() * 3;
    }
}
