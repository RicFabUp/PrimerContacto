package pa.gob.dntic.primer_contacto.exceptions;

public class ProductoNoEncontrado extends RuntimeException {
    public ProductoNoEncontrado(String codigo){
        super("No existe el producto " + codigo);
    }
}
