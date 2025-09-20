package balbucio.desafio.urlshortener.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@EqualsAndHashCode
public class RequestShorten {

    @NotBlank(message = "A URL não pode ser vazia.")
    @NotNull(message = "A URL não pode ser nula.")
    @Size(min = 1, max = 100, message = "A URL deve ter pelo menos 1 caractere e no máximo 50.")
    private String url;

}
