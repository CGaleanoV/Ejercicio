package ni.edu.uam.uam_fia.modelo;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

import org.openxava.annotations.NoFrame;
import org.openxava.annotations.View;

@View(name = "Simple", members = "numero, nombre")
@Entity
@Getter
@Setter
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Número corto identificador del cliente
    @Column(length = 6)
    private int numero;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Embedded
    @NoFrame
    private Direccion direccion;

    @Column(length = 20)
    private String telefono;

    @Column(length = 100)
    private String email;

}
