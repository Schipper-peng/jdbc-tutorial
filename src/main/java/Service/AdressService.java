package Service;

import bl.Util;
import dao.AdressDAO;
import entity.Adress;

import java.sql.Connection;
import java.util.List;

public class AdressService extends Util implements AdressDAO {
    Connection connection = getConnection();
    @Override
    public void add(Adress adress) {

    }

    @Override
    public List<Adress> getAll() {
        return List.of();
    }

    @Override
    public Adress getById(Long id) {
        return null;
    }

    @Override
    public void update(Adress adress) {

    }

    @Override
    public void remove(Adress adress) {

    }
}
