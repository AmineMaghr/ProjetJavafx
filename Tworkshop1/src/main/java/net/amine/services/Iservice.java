package net.amine.services;

import java.util.List;

public interface Iservice <Object>{
    void ajoute(Object obj);
    void modifier(Object obj);
    void supprimer(int id);
    List<Object> getAll();

}
