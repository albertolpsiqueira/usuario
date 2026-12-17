package com.albertolpsiqueira.usuario.businesses.dtos;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class TelefoneDTO {

    private Long id;
    private String numero;
    private String ddd;

}
