package dao;

import annotations.Component;

@Component(id = "dao")
public class DaoImpl implements IDao {
    @Override
    public double getData() {
        return 42.0;
    }
}
