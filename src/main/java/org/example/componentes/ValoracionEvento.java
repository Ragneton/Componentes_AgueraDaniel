package org.example.componentes;

import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;

/**
 * Componente visual para asignar una valoración a un evento,
 * entre 0 y 5.
 */
public class ValoracionEvento extends VBox {

    private final Slider slider;
    private final Label etiquetaValoracion;

    /**
     * Crea el control de valoración con un valor inicial de 0.
     */
    public ValoracionEvento() {
        slider = new Slider(0, 10, 0);
        etiquetaValoracion = new Label("Valoración: 0");

        slider.setMajorTickUnit(1);
        slider.setMinorTickCount(0);
        slider.setSnapToTicks(true);
        slider.setShowTickMarks(true);
        slider.setShowTickLabels(true);

        // Actualiza la etiqueta cuando cambia el valor del slider.
        slider.valueProperty().addListener((observable, valorAnterior, valorNuevo) -> {
            int valor = (int) Math.round(valorNuevo.doubleValue());
            etiquetaValoracion.setText("Valoración: " + valor);
        });

        getChildren().addAll(slider, etiquetaValoracion);
    }

    /**
     * Devuelve la valoración actual, redondeada al entero más cercano.
     *
     * @return valoración entre 0 y 10.
     */
    public int getValoracion() {
        return (int) Math.round(slider.getValue());
    }

    /**
     * Establece la valoración.
     *
     * @param valor valoración entre 0 y 10.
     * @throws IllegalArgumentException si el valor está fuera del rango.
     */
    public void setValoracion(int valor) {
        if (valor < 0 || valor > 10) {
            throw new IllegalArgumentException("La valoración debe estar entre 0 y 10");
        }

        slider.setValue(valor);
    }

    /**
     * Devuelve el Slider interno para permitir configuraciones adicionales.
     *
     * @return Slider utilizado por el componente.
     */
    public Slider getSlider() {
        return slider;
    }
}