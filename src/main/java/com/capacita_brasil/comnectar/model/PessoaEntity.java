package com.capacita_brasil.comnectar.model;

import com.capacita_brasil.comnectar.util.HashUtil;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pessoa")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_pessoa") // Cria uma coluna extra pra saber se é PF ou PJ
@DiscriminatorValue("PF")
public class PessoaEntity {


    @Id
    @Column(name = "id_hash", length = 32)
    private String idHash;

    // Tamanhos atualizados conforme seu script SQL otimizado
    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 11)
    private String cpf; // Na PF é o CPF, na PJ é o CPF do Representante

    @Column(nullable = false, length = 2)
    private String estado;

    @Column(nullable = false, length = 50)
    private String municipio;

    @Column(nullable = false, length = 200)
    private String endereco;

    @Column(length = 50)
    private String email;

    @Column(length = 20)
    private String whatsapp;

    @Column(length = 50)
    private String website;

    /**
     * Gatilho Automático:
     * Antes de salvar, verifica se é PJ ou PF e gera o Hash correspondente.
     */
    @PrePersist
    public void prePersist() {
        if (this.idHash != null) return;

        if (this instanceof PessoaJuridicaEntity pj) {
            // Se for empresa, a identidade (PK) vem do CNPJ
            this.idHash = HashUtil.generateHashId(pj.getCnpj());
        } else {
            // Se for pessoa física, a identidade vem do CPF
            this.idHash = HashUtil.generateHashId(this.cpf);
        }
    }
}