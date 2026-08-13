package pa.gob.dntic.primer_contacto;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pa.gob.dntic.primer_contacto.exceptions.PeticionInvalida;
import pa.gob.dntic.primer_contacto.exceptions.ProductoNoEncontrado;

import java.util.List;

@RestController
public class ProductoController {
    public record Producto(String codigo, String nombre, int precio){}

    @GetMapping("/productos/ejemplo")
    public Producto ejemplo(){
        return new Producto("P001", "Teclado", 100);
    }

    @GetMapping("/productos")
    public List<Producto> productos(){
        return List.of(
                new Producto("P001", "Teclado", 100),
                new Producto("P002", "Monitor", 150),
                new Producto("P003", "Mouse", 25)
        );
    }


    public List<Producto>PRODUCTO = List.of(
            new Producto("P001", "Teclado", 100),
            new Producto("P002", "Monitor", 150),
            new Producto("P003", "Mouse", 25)
    );

    @GetMapping("/productos/{codigo}")
    public Producto porCodigo(@PathVariable String codigo){
        //return PRODUCTO.stream().filter(p -> p.codigo().equals(codigo)).findFirst().orElse(null);
        return PRODUCTO.stream().filter(p -> p.codigo().equals(codigo))
                .findFirst()
                .orElseThrow(() -> new ProductoNoEncontrado(codigo));
    }


    @GetMapping("/productos/baratos")
    public List<Producto> productosBaratos(@RequestParam int max) {

        if (max < 0){
            throw new PeticionInvalida();
        }

        return  PRODUCTO.stream().filter(p -> p.precio() <= max).toList();
    }

}
