package ups.gui;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import ups.model.Player;

import java.util.UUID;

/**
 * Custom UI element for creating a player
 * @author Lucas , Felix
 */
public class PlayerNodeWrapper extends HBox {


    StringProperty name;
    ObjectProperty<Color> color;

    /**
     * Constructor of the class
     * @param name the nem
     * @param color the color
     * @param language
     * @param networkPlayer if the player is a network player
     */
    public PlayerNodeWrapper(StringProperty name, ObjectProperty<Color> color, StringProperty language, boolean networkPlayer, BooleanProperty ai) {
        this.name = name;
        this.color = color;

        Label label = new Label("Player Name: ");
        TextField textField = new TextField();
        ColorPicker colorPicker = new ColorPicker();
        CheckBox isAi = new CheckBox("AI");

        isAi.setId("label-inGame");
        label.setId("label-inGame");

        textField.textProperty().bindBidirectional(name);
        colorPicker.valueProperty().bindBidirectional(color);
        label.textProperty().bindBidirectional(language);
        isAi.selectedProperty().bindBidirectional(ai);

        setSpacing(10);
        if (networkPlayer) {
            textField.setEditable(true);

            getChildren().addAll(label, textField, colorPicker);
        } else {
            getChildren().addAll(label, textField, colorPicker, isAi);
        }
    }

    public StringProperty getNameProperty(){return name;}

    public ObjectProperty<Color> getColorProperty(){return color;}


    public String getName(){return name.get();}

    public Color getColor(){return color.get();}

    public void setName(String name){this.name.set(name);}

    public void setColor(Color color){this.color.set(color);}

}
