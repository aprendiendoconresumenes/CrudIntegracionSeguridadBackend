package Crud.Ejemplar.Services;

import Crud.Ejemplar.Dto.IngresarDto;
import Crud.Ejemplar.Dto.UsuarioDto;
import Crud.Ejemplar.Entity.Usuario;
import Crud.Ejemplar.Enums.RolDelUsuario;
import Crud.Ejemplar.Repository.UsuarioRepository;
import jakarta.annotation.PostConstruct;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServices {
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    //@Autowired
    //private BCryptPasswordEncoder bCryptPasswordEncoder;
    
    public boolean verificarUsuario(String email, String rawPassword) {
        
        Optional<Usuario> usuarioOpt = usuarioRepository.findFirstByEmail(email);
        
          if(usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            // Comparar contraseña en texto plano vs hash en BD
            if(new BCryptPasswordEncoder().matches(rawPassword, usuario.getContrasena())) {
                return true; // Credenciales válidas
            }
          }
        
        return false;
    }

    public UsuarioDto crearUsuario(IngresarDto ingresarDto) {
        Usuario usuario = new Usuario();

        usuario.setEmail(ingresarDto.getEmail());
        usuario.setNombre(ingresarDto.getNombre());
        usuario.setContrasena(new BCryptPasswordEncoder().encode(ingresarDto.getContrasena()));
        usuario.setRol(RolDelUsuario.CLIENTE);
        Usuario usuarioCreado = usuarioRepository.save(usuario);

        UsuarioDto dto = new UsuarioDto();
        dto.setId(usuarioCreado.getId());

        return dto;
    }

    public Boolean verificarSiElCorreoExiste(String email) {
        return usuarioRepository.findFirstByEmail(email).isPresent();
    }
    
    public Boolean verificarDatos(String email, String contrasena) {
        System.out.println("INICIA VERIFICACION DE DATOS");
        Optional<Usuario> optional = usuarioRepository.findFirstByEmail(email);
        Usuario usuario = optional.get();

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        if (encoder.matches(contrasena, usuario.getContrasena())) {
            System.out.println("la contrasena coincide");
            return true;
        }
        System.out.println("NO EXISTE");
        return false;
    }


    @PostConstruct
    public void crearCuentaAdministrador() {
        // Verifica si ya existe un usuario admin
        if (!usuarioRepository.existsByEmail("administrador@gmail.com")) {
            Usuario adminUser = new Usuario();
            adminUser.setEmail("administrador@gmail.com");
            adminUser.setNombre("admin");
            adminUser.setRol(RolDelUsuario.ADMINISTRADOR);
            adminUser.setContrasena(new BCryptPasswordEncoder().encode("ADMINISTRADOR"));
            usuarioRepository.save(adminUser);
            System.out.println("La Cuenta Admin fue creada con exito.");
        } else {
            System.out.println("La Cuenta Admin ya Existe.");
        }
    }
    
}
