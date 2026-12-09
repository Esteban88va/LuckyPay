package com.example.luckypay.dtos;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AdministradorDtoResponse extends UsuarioDtoResponse {

    private String telefonoCorporativo;

    // extraemos el tipo de documento para mostrarlo en la respuesta
    private String nomTipoDoc;

}