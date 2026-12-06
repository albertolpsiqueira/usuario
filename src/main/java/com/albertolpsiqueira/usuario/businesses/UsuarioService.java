package com.albertolpsiqueira.usuario.businesses;

import com.albertolpsiqueira.usuario.businesses.converters.UsuarioConverter;
import com.albertolpsiqueira.usuario.businesses.dtos.UsuarioDTO;
import com.albertolpsiqueira.usuario.infrastructure.entities.Usuario;
import com.albertolpsiqueira.usuario.infrastructure.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;

    public UsuarioDTO salvaUsuario(UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
        return usuarioConverter.paraUsuarioDTO(usuarioRepository.save(usuario));
    }

}
