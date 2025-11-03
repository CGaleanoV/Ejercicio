package ni.edu.uam.uam_fia.modelo;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.math.BigDecimal;

import org.openxava.annotations.DescriptionsList;
import org.openxava.annotations.Money;
import org.openxava.annotations.Files;
import org.openxava.annotations.TextArea;

@Entity
@Getter
@Setter
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200, nullable = false)
    private String descripcion;

    // Nuevo: número identificador corto del producto
    private int numero;

    @ManyToOne(fetch = FetchType.LAZY) // removed redundant optional=true
    @DescriptionsList
    private Categoria categoria;

    @Money
    @Column(precision = 12, scale = 2)
    private BigDecimal precio;

    @Files
    @Column(length = 32)
    private String fotos; // clave para galería de archivos

    @TextArea
    @Lob
    private String observaciones;

}
