package pa.gob.dntic.primer_contacto.exceptions;

public class PeticionInvalida extends RuntimeException{
    public PeticionInvalida(){
        super("El valor debe ser mayor a 0");
    }
}
