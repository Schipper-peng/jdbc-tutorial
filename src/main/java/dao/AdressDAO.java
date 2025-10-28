package dao;

import entity.Adress;

import java.util.List;

public interface AdressDAO {
    //create
    void add(Adress adress);
    //read
    List<Adress> getAll();
    Adress getById(Long id);
    //update
    void update(Adress adress);
    //delete
    void remove(Adress adress);
}
