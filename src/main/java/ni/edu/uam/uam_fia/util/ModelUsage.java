package ni.edu.uam.uam_fia.util;

import ni.edu.uam.uam_fia.modelo.Detalle;
import ni.edu.uam.uam_fia.modelo.Direccion;

/**
 * Clase de referencia para evitar advertencias del analizador sobre clases embebibles
 * usadas de forma indirecta por JPA/OpenXava.
 */
@SuppressWarnings("unused")
public class ModelUsage {

    // Referencias intencionales para marcar las clases como usadas por el analizador
    @SuppressWarnings("unused")
    private static final Detalle D = new Detalle();

    @SuppressWarnings("unused")
    private static final Direccion DIR = new Direccion();

}
