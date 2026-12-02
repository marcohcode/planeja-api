package io.github.ds.planeja.dominio.cartao.dto;
import io.github.ds.planeja.dominio.cartao.model.BandeiraCartao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

//Data Acess Object
// o que chega no front end é o dto, e não a classe entity, por segurança e outros fatores

public record CartaoForm(
        @NotBlank(message = "Campo obrigatório.")
        String nome,
        @NotNull(message = "Campo obrigatóro")
        BandeiraCartao bandeira) {
}

