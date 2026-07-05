package metier;

import annotations.Component;
import annotations.InjectConstructor;
import dao.IDao;

/**
 * Démonstration de l'injection par CONSTRUCTEUR.
 */
@Component(id = "metierConstructor")
public class MetierConstructorImpl implements IMetier {

    private final IDao dao;

    @InjectConstructor(refs = {"dao"})
    public MetierConstructorImpl(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        return dao.getData() * 4;
    }
}
