package br.edu.fametro.cadastro_inscricoes.recorde;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record InscricaoRequest(
        @NotBlank(message = "O nome do participante é obrigatório")
        String nomeParticipante,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(regexp = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$", message = "O e-mail deve ter um formato válido")
        String email,

        @NotBlank(message = "O título da oficina é obrigatório")
        String tituloOficina,

        @NotNull(message = "A data da inscrição é obrigatória")
        LocalDate dataInscricao
) {}
