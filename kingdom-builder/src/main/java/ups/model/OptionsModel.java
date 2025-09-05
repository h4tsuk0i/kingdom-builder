package ups.model;


import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * Model for the Options
 * @author Lucas
 */

public class OptionsModel {

    StringProperty language = new SimpleStringProperty();
    StringProperty theme = new SimpleStringProperty();


    /**
     * Constructor of the class
     */
    public OptionsModel() {
        language.addListener((observable, oldValue, newValue) -> System.out.println(newValue));
        theme.addListener((observable, oldValue, newValue) -> System.out.println(newValue));
    }

    public StringProperty languageProperty() {return language;}

    public void setLanguage(String language) {this.language.set(language);}
    public String getLanguage() {return language.get();}

    public StringProperty themeProperty() {return theme;}
    public void setTheme(String theme) {this.theme.set(theme);}
    public String getTheme() {return theme.get();}

}
