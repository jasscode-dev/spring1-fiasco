package com.example.springfiasco1.Ninjas.Model;
import com.example.springfiasco1.Missoes.Model.MissoesModel;
import jakarta.persistence.*;

@Entity //Transforma uma class em uma entidade do DB
@Table(name ="cadastro")
public class NinjaModel  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String email;
    private int age;
    @ManyToOne //uma missao para um ninja
    @JoinColumn(name="id_missoes") //chave estrangeira
    private MissoesModel missoes;

    public NinjaModel() {
    }
    public NinjaModel(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
