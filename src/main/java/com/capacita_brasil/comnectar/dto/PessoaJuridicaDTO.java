package com.capacita_brasil.comnectar.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.br.CNPJ;
import org.hibernate.validator.constraints.br.CPF;

public record PessoaJuridicaDTO(

        // --- DADOS DA EMPRESA ---
        @NotBlank(message = "O Nome Fantasia é obrigatório")
        @Size(max = 100, message = "O nome fantasia deve ter no máximo 100 caracteres")
        String nomeFantasia,

        @NotBlank(message = "O CNPJ é obrigatório")
        @CNPJ(message = "CNPJ inválido. Verifique os dígitos.") // Validação oficial brasileira
        String cnpj,

        // --- DADOS DO REPRESENTANTE (Vai para a Tabela Pai) ---
        // Na PJ, o 'Nome' da tabela Pessoa é o nome do Representante
        @NotBlank(message = "O Nome do Representante é obrigatório")
        @Size(max = 100, message = "Nome do representante deve ter máx 100 caracteres")
        String nomeRepresentante,

        @NotBlank(message = "O CPF do Representante é obrigatório")
        @CPF(message = "CPF do representante inválido") // Validação oficial brasileira
        String cpfRepresentante,

        // --- ENDEREÇO E CONTATO (Comuns) ---

        @NotBlank(message = "O Estado é obrigatório")
        @Size(min = 2, max = 2, message = "Use a sigla do estado (Ex: CE, SP)")
        String estado,

        @NotBlank(message = "O Município é obrigatório")
        @Size(max = 50, message = "Município deve ter máx 50 caracteres")
        String municipio,

        @NotBlank(message = "O Endereço é obrigatório")
        @Size(max = 200, message = "Endereço deve ter máx 200 caracteres")
        String endereco,

        @Email(message = "Formato de e-mail inválido")
        String email,

        // Regex que aceita formatos com e sem máscara:
        // Ex: (11) 99999-9999 ou 11999999999 ou +55...
        @Pattern(regexp = "^(\\+?\\d{2}\\s?)?(\\(?\\d{2}\\)?\\s?)?\\d{4,5}-?\\d{4}$",
                message = "WhatsApp inválido. Formatos aceitos: (XX) XXXXX-XXXX ou apenas números")
        String whatsapp,

        @Pattern(regexp = "^(http|https)://.*$", message = "O site deve começar com http:// ou https://")
        String website
) {}