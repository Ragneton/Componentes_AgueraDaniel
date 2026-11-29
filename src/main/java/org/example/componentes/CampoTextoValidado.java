package org.example.componentes;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class CampoTextoValidado extends HBox {

    private final TextField campo;
    private final Label mensajeError;
    private EventHandler<ActionEvent> onValidacion;

    public CampoTextoValidado() {
        campo = new TextField();
        mensajeError = new Label();

        campo.setPromptText("Escribe aquí");
        mensajeError.setText("Este campo es obligatorio");
        mensajeError.setVisible(false);
        mensajeError.setManaged(false);

        getChildren().addAll(campo, mensajeError);
    }

    /**
     * Comprueba que el campo contenga texto.
     *
     * @return true si contiene texto; false si está vacío o solo tiene espacios.
     */
    public boolean validar() {
        boolean valido = textoValido(campo.getText());

        mensajeError.setVisible(!valido);
        mensajeError.setManaged(!valido);

        if (onValidacion != null) {
            onValidacion.handle(new ActionEvent(this, this));
        }

        return valido;
    }

    /**
     * Devuelve el texto introducido, sin espacios sobrantes al principio o al final.
     *
     * @return texto del campo.
     */
    public String getTexto() {
        return campo.getText().trim();
    }

    /**
     * Establece el texto del campo.
     *
     * @param texto que se quiere mostrar.
     */
    public void setTexto(String texto) {
        campo.setText(texto);
    }

    /**
     * Configura el texto de ayuda que aparece dentro del campo.
     *
     * @param texto texto de ayuda.
     */
    public void setTextoAyuda(String texto) {
        campo.setPromptText(texto);
    }

    /**
     * Configura el mensaje que se muestra cuando la validación falla.
     *
     * @param texto mensaje de error.
     */
    public void setMensajeError(String texto) {
        mensajeError.setText(texto);
    }

    /**
     * Comprueba si un texto contiene algún carácter que no sea un espacio.
     *
     * @param texto texto que se quiere comprobar.
     * @return true si contiene texto válido; false si es null, está vacío o solo tiene espacios.
     */
    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    /**
     * Establece el manejador que se ejecutará cuando se valide el campo.
     *
     * @param manejador código que recibirá el evento de validación.
     */
    public void setOnValidacion(EventHandler<ActionEvent> manejador) {
        this.onValidacion = manejador;
    }
}