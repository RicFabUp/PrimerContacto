package pa.gob.dntic.primer_contacto;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SaludoController {

    public record Solicitud(String id, String tipo, String nivel){}

    @GetMapping("/hola")
    public String hola(){
        return "¡HOLA!!";
    }

    @GetMapping("/version")
    public String version(){
        return "API DNTIC v1";
    }

    @GetMapping("/estado")
    public String estado(){
        return "en linea";
    }

    @GetMapping("/hola/{nombre}")
    public String holaNombre(@PathVariable String nombre){
        return "Hola, " + nombre;
    }

    @GetMapping("/eco/{mensaje}")
    public String eco(@PathVariable String mensaje){
        return mensaje;
    }

    @GetMapping("/doble/{numero}")
    public int doble(@PathVariable int numero){
        return numero * 2;
    }


    @GetMapping("/solicitud/ejemplo")
    public Solicitud ejemplo(){
        return new Solicitud("sol-1", "Incidente", "Alta");
    }

    @GetMapping("/solicitud/ejemplo2")
    public List<Solicitud> ejemplo2(){
        return List.of(
                new Solicitud("id1", "Incidencia", "alta"),
                new Solicitud("id2", "problems", "baja")
        );
    }


    public List<Solicitud> solicitudes = List.of(
            new Solicitud("id1", "incidencia", "alta"),
            new Solicitud("id2", "problema", "baja")
    );


    @GetMapping("/solicitud/{id}")
    public Solicitud primeraSolicitud(@PathVariable String id){
        return solicitudes.stream().filter(s -> s.id.equals(id)).findFirst().orElseGet(null);
    }



}
