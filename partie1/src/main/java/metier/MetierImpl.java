package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("metier")
public class MetierImpl implements IMetier {

    // Dépendance vers l'ABSTRACTION IDao => couplage faible
    @Autowired
    private IDao dao;

    // Constructeur vide requis par Spring (annotations) et par la réflexivité
    public MetierImpl() {
    }

    // Constructeur utilisé pour l'injection par constructeur (statique / XML)
    public MetierImpl(IDao dao) {
        this.dao = dao;
    }

    // Setter utilisé pour l'injection par setter (dynamique / XML)
    public void setDao(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        return dao.getData() * 2;
    }
}
