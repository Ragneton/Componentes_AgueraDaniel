package org.example.componentes;

import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;

/**
 * Componente visual que permite valorar un evento mediante un slider
 * con valores del 1 al 10.
 */
public class ValoracionEvento extends VBox {

    private final Slider slider;
    private final Label etiqueta;

    /**
     * Crea el componente con una valoración inicial de 5 y un rango de 1 a 10.
     */
    public ValoracionEvento() {
        slider = new Slider(1, 10, 5);

        slider.setShowTickMarks(true);
        slider.setShowTickLabels(true);
        slider.setMajorTickUnit(1);
        slider.setMinorTickCount(0);
        slider.setSnapToTicks(true);
        slider.setPrefWidth(300);

        etiqueta = new Label("Valoración: 5");

        slider.valueProperty().addListener((observable, valorAnterior, valorNuevo) -> {
            etiqueta.setText("Valoración: " + Math.round(valorNuevo.doubleValue()));
        });

        getChildren().addAll(slider, etiqueta);
    }

    /**
     * Devuelve la valoración actual como un número entero.
     *
     * @return valoración entre 1 y 10
     */
    public int getValoracion() {
        return (int) Math.round(slider.getValue());
    }

    /**
     * Establece la valoración.
     *
     * @param valor valoración entre 1 y 10
     * @throws IllegalArgumentException si el valor está fuera del rango
     */
    public void setValoracion(int valor) {
        if (valor < 1 || valor > 10) {
            throw new IllegalArgumentException("La valoración debe estar entre 1 y 10");
        }

        slider.setValue(valor);
    }

    /**
     * Devuelve el slider interno.
     *
     * @return slider del componente
     */
    public Slider getSlider() {
        return slider;
    }
}