package es.nathan.tareangm;

/**
 * Implementación de figura geométrica: Cuadrado
 * @author Nathan González Mercado - Programador/Tester
 */

public class Cuadrado implements Figura{
    private int lado;

    /**
     * Constructor
     * @param lado medida del lado.
     */
    public Cuadrado (int lado) {
        this.lado = lado;
    }

    /* Getter y Setter*/

    public int getLado() {
        return this.lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }

    @Override
    public String toString() {
        return "Cuadrado{" + "lado =" + this.lado + "}";
    }

    /* Implementación interfaz figura */
    @Override
    public double calcularArea() {
        return this.lado * this.lado
    }

    @Override
    public double calcularPerimetro() {
        return this.lado * 4;
    }

}
