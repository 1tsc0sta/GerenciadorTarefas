package model;

import java.util.ArrayList;
import java.util.Scanner;

public class Tarefas {
    public String nomeTarefa;
    public String dataInicio;
    public String descricao;
    public String dataTermino;
    public String importancia;

    public ArrayList<Tarefas> listaTarefa;

    public Tarefas() {
        //iniciar um objeto sem seus atributos


    }

    public Tarefas(String nomeTarefa, String importancia, String dataInicio, String descricao, String dataTermino) {
        this.nomeTarefa = nomeTarefa;
        this.importancia = importancia;
        this.dataInicio = dataInicio;               //inicia um objeto com seus atributod
        this.descricao = descricao;
        this.dataTermino = dataTermino;
    }

    public ArrayList<Tarefas> getTarefa() {
        return listaTarefa;  //colocar no tarefaDao
    }


    public String getNomeTarefa() {
        return nomeTarefa;  //colocar no tarefaDao
    }

    public void setNomeTarefa(String nomeTarefa) {
        this.nomeTarefa = nomeTarefa;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        this.dataInicio = dataInicio;
    }

    public String getImportancia() {
        return importancia;
    }

    public void setImportancia(String importancia) {
        this.importancia = importancia;
    }

    public String getDataTermino() {
        return dataTermino;
    }

    public void setDataTermino(String dataTermino) {
        this.dataTermino = dataTermino;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
