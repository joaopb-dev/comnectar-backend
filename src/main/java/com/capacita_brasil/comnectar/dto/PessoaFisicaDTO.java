package com.capacita_brasil.comnectar.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.br.CPF;

public record PessoaFisicaDTO(

        // --- DADOS PESSOAIS ---
        @NotBlank(message = "O Nome é obrigatório")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @NotBlank(message = "O CPF é obrigatório")
        @CPF(message = "CPF inválido. Verifique os dígitos.")
        String cpf,

        // --- ENDEREÇO E CONTATO ---

        @NotBlank(message = "O Estado é obrigatório")
        @Size(min = 2, max = 2, message = "Use a sigla do estado (Ex: CE)")
        String estado,

        @NotBlank(message = "O Município é obrigatório")
        @Size(max = 50, message = "Município deve ter máx 50 caracteres")
        String municipio,

        @NotBlank(message = "O Endereço é obrigatório")
        @Size(max = 200, message = "Endereço deve ter máx 200 caracteres")
        String endereco,

        @Email(message = "Formato de e-mail inválido")
        String email,

        // Regex que aceita formatos com e sem máscara (+55, parênteses, hífen ou puro)
        @Pattern(regexp = "^(\\+?\\d{2}\\s?)?(\\(?\\d{2}\\)?\\s?)?\\d{4,5}-?\\d{4}$",
                message = "WhatsApp inválido")
        String whatsapp,

        @Pattern(regexp = "^(http|https)://.*$", message = "O site deve começar com http:// ou https://")
        String website
) {}