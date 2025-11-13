package entidades;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.time.LocalDate;

//Elemento raiz, el nombre que tendrá la

public class pokemon implements Serializable {


    private int id;
    private String nome;
    private LocalDate nacemento;
    private int entradaPokedex;
    private int adestrador;

    public pokemon(String nome, LocalDate nacemento, int entradaPokedex, int adestrador) {
        this.nome = nome;
        this.nacemento = nacemento;
        this.entradaPokedex = entradaPokedex;
        this.adestrador = adestrador;
    }


    public pokemon() {

    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNacemento(LocalDate nacemento) {
        this.nacemento = nacemento;
    }

    public void setEntradaPokedex(int entradaPokedex) {
        this.entradaPokedex = entradaPokedex;
    }

    public void setAdestrador(int adestrador) {
        this.adestrador = adestrador;
    }


    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getNacemento() {
        return nacemento;
    }

    public int getEntradaPokedex() {
        return entradaPokedex;
    }

    public int getAdestrador() {
        return adestrador;
    }


}
