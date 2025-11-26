package entidades;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

//Elemento raiz, el nombre que tendrá la
@Entity
@Table(name = "pokemon")
public class pokemon implements Serializable {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "nome")
    private String nome;
    @Column(name = "nacemento")
    private Date nacemento;
    @Column(name = "entradaPokedex")
    private int entradaPokedex;
    @Column(name = "adestrador")
    private int adestrador;

    public pokemon(String nome, Date nacemento, int entradaPokedex, int adestrador) {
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

    public void setNacemento(Date nacemento) {
        this.nacemento = nacemento;
        ;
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

    public Date getNacemento() {
        return nacemento;
    }

    public int getEntradaPokedex() {
        return entradaPokedex;
    }

    public int getAdestrador() {
        return adestrador;
    }


}
