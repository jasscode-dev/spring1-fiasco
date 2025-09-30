package com.example.springfiasco1.Missoes.Model;


import com.example.springfiasco1.Ninjas.Model.NinjaModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="missoes")
public class MissoesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    String nome;
    String dificuldade;

    @OneToMany(mappedBy = "missoes") // @OneToMany - uma missao pode ter varios ninjas // chave estrangeira pra conectar(mappear) mappedBy = "missoes"
    private List<NinjaModel> ninjas;
}
