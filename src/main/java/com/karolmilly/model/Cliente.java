package com.karolmilly.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.math.BigDecimal;
import jakarta.persistence.Column;

@Entity
public class Cliente{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;

     public Cliente(){
        
    }

    public Cliente(String nome, String email, String telefone){
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }
    @Column(
    name = "saldo_devedor",
    precision = 10,
    scale = 2,
    nullable = false
)
private BigDecimal saldoDevedor = BigDecimal.ZERO;


    public Long getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    public String getEmail(){
        return email;
    }
    public String getTelefone(){
        return telefone;
    }
    public BigDecimal getSaldoDevedor(){
        return saldoDevedor;
    }


    public void setId(Long id){
        this.id = id;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setTelefone(String telefone){
        this.telefone = telefone;
    }
    public void setSaldoDevedor(BigDecimal saldoDevedor){
        this.saldoDevedor = saldoDevedor;
    }


}