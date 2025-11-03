package ni.edu.uam.uam_fia.modelo;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@SuppressWarnings("unused")
@Embeddable
@Getter
@Setter
public class Detalle {

    private int cantidad;

    @ManyToOne(fetch = FetchType.LAZY)
    private Producto producto;

}
