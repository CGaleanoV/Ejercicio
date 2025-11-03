package ni.edu.uam.uam_fia.calculadores;

import lombok.Getter;
import lombok.Setter;

import org.openxava.calculators.ICalculator;
import org.openxava.jpa.XPersistence;

import javax.persistence.Query;

@Getter
@Setter
public class CalculadorSiguienteNumeroParaAnyo implements ICalculator {

    int anyo; // inyectado antes de calcular

    @Override
    public Object calculate() {
        Query query = XPersistence.getManager()
                .createQuery("select max(f.numero) from Factura f where f.anyo = :anyo");
        query.setParameter("anyo", anyo);
        Number ultimo = (Number) query.getSingleResult();
        if (ultimo == null) return 1;
        return ultimo.intValue() + 1;
    }

}
