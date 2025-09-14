package Crud.Ejemplar.Repository;

import Crud.Ejemplar.Entity.Producto;
import Crud.Ejemplar.Entity.Usuario;
import Crud.Ejemplar.Enums.RolDelUsuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository <Usuario,Long>{
    
        
    Optional<Usuario> findFirstByEmail (String email);
    
    Usuario findByRol(RolDelUsuario userRole);
    
    boolean existsByEmail(String email);//Verifica si existe el email en base al string
    //suministrado
    
    Usuario findUsuarioById(Long id);
    
}
