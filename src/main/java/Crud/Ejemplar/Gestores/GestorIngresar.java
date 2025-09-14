package Crud.Ejemplar.Gestores;

import Crud.Ejemplar.Dto.IngresarDto;
import Crud.Ejemplar.Entity.Usuario;
import Crud.Ejemplar.Repository.UsuarioRepository;
import Crud.Ejemplar.Seguridad.JwtUtil;
import Crud.Ejemplar.Seguridad.UserDetailsServiceImpl;
import Crud.Ejemplar.Services.UsuarioServices;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
@RequiredArgsConstructor
@CrossOrigin
public class GestorIngresar {
    
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UsuarioRepository userRepository;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    UsuarioServices usuarioService;

    @Autowired
    UserDetailsServiceImpl userDetailsService;

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";

    @PostMapping("/ingresar")
    public void createAtuhenticationToken(@RequestBody IngresarDto dto,
            HttpServletResponse response) throws IOException, JSONException {

            dto.toString();
        
        if (usuarioService.verificarDatos(dto.getEmail(), dto.getContrasena())) {
            final UserDetails userDetails = userDetailsService.loadUserByUsername(dto.getEmail());
            Optional<Usuario> optionalUser = userRepository.findFirstByEmail(userDetails.getUsername());
            final String jwt = jwtUtil.generateToken(userDetails.getUsername());

            if (optionalUser.isPresent()) {
                response.getWriter().write(new JSONObject()
                        .put("userId", optionalUser.get().getId())
                        .put("role", optionalUser.get().getRol())
                        .toString()
                );

                response.addHeader("Access-Control-Expose-Headers", "Authorization");
                response.addHeader("Access-Control-Allow-Headers", "Authorization, X-PINGOTHER, Origin, "
                        + "X-Requested-With, Content-Type, Accept, X-Custom-Header");

                System.out.println("Token => " + jwt);
                response.addHeader(HEADER_STRING, TOKEN_PREFIX + jwt);
            }
        }
    }

    @PostMapping("/registrate")
    public ResponseEntity<?> crearCliente(@RequestBody IngresarDto dto) {

        System.out.println(dto.toString());

        if (usuarioService.verificarSiElCorreoExiste(dto.getEmail())) {
            System.out.println("EMAIL ES NULO");
            return new ResponseEntity<>("User already exists", HttpStatus.NOT_ACCEPTABLE);
        }
        usuarioService.crearUsuario(dto);
        System.out.println("SE CREO EL USUARIO CON EXITO");
        return new ResponseEntity<>("se creo con exito el usuario", HttpStatus.OK);
    }

    
}
