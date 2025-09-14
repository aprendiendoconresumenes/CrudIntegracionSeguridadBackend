package Crud.Ejemplar.Gestores;

import Crud.Ejemplar.Dto.ProductoDto;
import Crud.Ejemplar.Services.ProductoServices;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/invitado")
@RequiredArgsConstructor
@CrossOrigin
public class GestorInvitadoProductos {
    
    @Autowired
    ProductoServices adminProductService;
    
    @GetMapping("/recuperarProductos")
    public ResponseEntity<List<ProductoDto>> recuperarProductos() {
        List<ProductoDto> products = adminProductService.recuperarTodosLosProductos();
        return ResponseEntity.ok(products);
    }
    
}
