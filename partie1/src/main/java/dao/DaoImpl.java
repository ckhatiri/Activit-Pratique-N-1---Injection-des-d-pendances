package dao;

import org.springframework.stereotype.Repository;

@Repository("dao")
public class DaoImpl implements IDao {

    @Override
    public double getData() {
        // Simule une lecture de donnée (ex: depuis une base de données)
        return 42.0;
    }
}
