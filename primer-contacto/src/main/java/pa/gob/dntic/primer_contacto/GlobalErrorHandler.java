package pa.gob.dntic.primer_contacto;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pa.gob.dntic.primer_contacto.exceptions.ErrorRespuesta;
import pa.gob.dntic.primer_contacto.exceptions.PeticionInvalida;
import pa.gob.dntic.primer_contacto.exceptions.ProductoNoEncontrado;

@RestControllerAdvice
public class GlobalErrorHandler {

    @ExceptionHandler(ProductoNoEncontrado.class)
    public ResponseEntity<ErrorRespuesta> noEncontrado(ProductoNoEncontrado ex){
        //public ResponseEntity<String> noEncontrado(ProductoNoEncontrado ex){
        ErrorRespuesta cuerpo = new ErrorRespuesta(404, ex.getMessage());
        //return ResponseEntity.status(404).body(ex.getMessage());
        return ResponseEntity.status(404).body(cuerpo);
    }

    @ExceptionHandler(PeticionInvalida.class)
    public ResponseEntity<ErrorRespuesta> peticionInvalida(PeticionInvalida ex){
        ErrorRespuesta cuerpo = new ErrorRespuesta(400, ex.getMessage());
        return ResponseEntity.status(400).body(cuerpo);
    }
}
