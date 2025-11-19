package Modelos;

import java.util.Date;

public class CambioNota {
    public int estudianteId;
    public int materiaId;
    public double notaAnterior;
    public double notaNueva;
    public Date fecha;

    public CambioNota(int estudianteId, int materiaId, double notaAnterior, double notaNueva) {
        this.estudianteId = estudianteId;
        this.materiaId = materiaId;
        this.notaAnterior = notaAnterior;
        this.notaNueva = notaNueva;
        this.fecha = new Date();
    }
}
