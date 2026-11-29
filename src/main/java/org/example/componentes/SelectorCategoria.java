package org.example.componentes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;

/**
 * Componente visual que permite seleccionar una categoría.
 * Las categorías se pueden configurar desde el código.
 */
public class SelectorCategoria extends VBox {

    private final ComboBox<String> selector;

    /**
     * Crea el selector con las categorías Música y Cultura.
     */
    public SelectorCategoria() {
        selector = new ComboBox<>();

        ObservableList<String> categorias = FXCollections.observableArrayList(
                "Música",
                "Cultura"
        );

        selector.setItems(categorias);
        selector.setPromptText("Selecciona una categoría");

        getChildren().add(selector);
    }

    /**
     * Devuelve la categoría seleccionada.
     *
     * @return categoría seleccionada o null si no se ha elegido ninguna.
     */
    public String getCategoriaSeleccionada() {
        return selector.getValue();
    }

    /**
     * Establece la categoría seleccionada.
     *
     * @param categoria categoría que se quiere seleccionar.
     */
    public void setCategoriaSeleccionada(String categoria) {
        selector.setValue(categoria);
    }

    /**
     * Sustituye las categorías disponibles en el desplegable.
     *
     * @param categorias nuevas categorías.
     */
    public void setCategorias(String... categorias) {
        selector.getItems().setAll(categorias);
    }

    /**
     * Devuelve el desplegable interno para permitir configuraciones adicionales.
     *
     * @return ComboBox utilizado por el componente.
     */
    public ComboBox<String> getSelector() {
        return selector;
    }
}