package dao;

import model.Tarefas;

import java.util.ArrayList;

public class TarefaDao {
    public ArrayList<Tarefas> listaTarefas;

    public TarefaDao() {
        listaTarefas = new ArrayList<>();
    }

    public ArrayList<Tarefas> getListaTarefas() {
        return listaTarefas;
    }
}


