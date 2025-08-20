package org.sjbsb.apidozero.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Ninja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String vila;

    private String ranque;

    public Ninja() { }

    public Ninja(String nome, String vila, String ranque) {
        this.nome = nome;
        this.vila = vila;
        this.ranque = ranque;
    }

    public Long getId() { return id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getVila() { return vila; }
    public void setVila(String vila) { this.vila = vila; }

    public String getRanque() { return ranque; }
    public void setRanque(String ranque) { this.ranque = ranque; }

    @Override
    public String toString() {
        return "Ninja{" +
                "nome='" + nome + '\'' +
                ", vila='" + vila + '\'' +
                ", ranque='" + ranque + '\'' +
                '}';
    }
}
