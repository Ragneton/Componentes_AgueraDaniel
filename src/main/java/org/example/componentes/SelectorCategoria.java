package org.example.componentes;

import javafx.collections.FXCollections;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;

/**
 * Componente visual que permite seleccionar una opción de una lista.
 */
public class SelectorCategoria extends VBox {

    private final ComboBox<String> selector;

    /**
     * Crea el selector vacío.
     */
    public SelectorCategoria() {
        selector = new ComboBox<>();
        selector.setPromptText("Selecciona una opción");

        getChildren().add(selector);
    }

    /**
     * Devuelve la opción seleccionada.
     *
     * @return opción seleccionada o null si no hay ninguna.
     */
    public String getCategoriaSeleccionada() {
        return selector.getValue();
    }

    /**
     * Selecciona una opción.
     *
     * @param categoria opción que se quiere seleccionar.
     */
    public void setCategoriaSeleccionada(String categoria) {
        selector.setValue(categoria);
    }

    /**
     * Establece las opciones disponibles.
     *
     * @param categorias opciones que aparecerán en el desplegable.
     */
    public void setCategorias(String... categorias) {
        selector.setItems(FXCollections.observableArrayList(categorias));
    }

    /**
     * Establece el texto de ayuda del desplegable.
     *
     * @param texto texto que se muestra cuando no hay selección.
     */
    public void setTextoAyuda(String texto) {
        selector.setPromptText(texto);
    }
}