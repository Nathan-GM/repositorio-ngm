package es.nathan.tareangm;

/**
 * Implementación de figura geométrica: Circulo
 * @author Nathan González Mercado - Programador/Tester
 */

public class Circulo implements Figura { // Figura no implementada aun.
    private int radio;

    /**
     * Constructor
     * @param radio medida del radio.
     */
    public Circulo (int radio) {
        this.radio = radio;
    }

    /* Getter y Setter*/

    public int getRadio() {
        return this.radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
    }

    @Override
    public String toString() {
        return "Circulo{" + "radio =" + this.radio + "}";
    }

    /* Implementación interfaz figura */
    @Override
    public double calcularArea() {
        return Math.pow(this.radio, 2) * Math.PI;
    }

    @Override
    public double calcularPerimetro() {
        return Math.PI * 2 * this.radio;
    }
}