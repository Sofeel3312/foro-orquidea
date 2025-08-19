package foro.orquidea.api.domain.usuarioperfil;

import foro.orquidea.api.domain.perfil.Perfil;
import foro.orquidea.api.domain.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioPerfilRepository extends JpaRepository<UsuarioPerfil, Long> {
    boolean existsByUsuarioAndPerfil(Usuario usuario, Perfil perfil);
}
