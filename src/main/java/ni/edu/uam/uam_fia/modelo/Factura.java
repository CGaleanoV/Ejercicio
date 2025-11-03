package ni.edu.uam.uam_fia.modelo;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.Collection;
import java.time.LocalDate;

import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.PropertyValue;
import org.openxava.annotations.ListProperties;
import org.openxava.annotations.Required;
import org.openxava.annotations.View;
import org.openxava.annotations.ReferenceView;
import org.openxava.annotations.TextArea;
import org.openxava.calculators.CurrentYearCalculator;
import org.openxava.calculators.CurrentLocalDateCalculator;

import ni.edu.uam.uam_fia.calculadores.CalculadorSiguienteNumeroParaAnyo;

@View(members = "anyo, numero, fecha;" +
        "cliente;" +
        "detalles;" +
        "observaciones")
@Entity
@Getter
@Setter
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 4)
    @DefaultValueCalculator(CurrentYearCalculator.class)
    private int anyo;

    @Column(length = 6)
    @DefaultValueCalculator(value = CalculadorSiguienteNumeroParaAnyo.class,
            properties = @PropertyValue(name = "anyo")
    )
    private int numero;

    @Required
    @DefaultValueCalculator(CurrentLocalDateCalculator.class)
    private LocalDate fecha;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) // El cliente es obligatorio
    @ReferenceView("Simple")
    private Cliente cliente;

    @ElementCollection
    @ListProperties("producto.numero, producto.descripcion, cantidad")
    private Collection<Detalle> detalles;

    @TextArea
    private String observaciones;

}
