package ups.gui;

import javafx.beans.property.*;
import javafx.scene.effect.Light;
import javafx.scene.effect.Lighting;
import javafx.scene.shape.StrokeLineJoin;
import ups.model.*;
import ups.model.FieldTile;
import ups.model.Player;
import ups.model.TileType;
import ups.util.MathUtils;


import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import ups.util.TileConversion;

import java.util.ArrayList;
import java.util.List;

/**
 * Class to create a hexagon tile
 * @author Lucas, Jacqueline, Felix
 */
public class Tile extends StackPane {



    public interface ClickHandler {
        void OnClick(int x, int y);
    }

    int xCoordinate;
    int yCoordinate; // Coordinates of the Tile on the Field

    private final ObjectProperty<TileType> tileType;
    private final ObjectProperty<Player> owner;
    private final FieldTile fieldTile;
    private final List<Tile> neighbors = new ArrayList<>();
    private final BooleanProperty constructionProperty;

    /**
     * Constructor of the class
     * @param HEX_SIZE the size of the hexagon
     * @param hexWidth the width of the hexagon
     * @param hexHeight the height of the hexagon
     * @param x parameter for the row position of the tile
     * @param y parameter for the column position of the tile
     */
    public Tile(double HEX_SIZE, double hexWidth, double hexHeight, int x, int y, FieldTile fieldTile, ClickHandler Handler) {


        // SET UP VARIABLES IN TILE
        // ---------------------------------------------------------------------------------------------------------------------------
        this.fieldTile = fieldTile;
        tileType = fieldTile.getTypeProperty();
        owner = fieldTile.getOwnerProperty();
        constructionProperty = fieldTile.constructibleProperty();
        xCoordinate = x;
        yCoordinate = y;


        // ONLY VISUALS
        // ---------------------------------------------------------------------------------------------------------------------------

        Polygon hex = new Polygon();
        for (int i = 0; i < 6; i++) {

            double angle = Math.toRadians(60 * i - 30);
            double xHex = HEX_SIZE * Math.cos(angle);
            double yHex = HEX_SIZE * Math.sin(angle);
            hex.getPoints().addAll(xHex, yHex);
        }
        hex.setStroke(Color.BLACK);
        hex.setStrokeWidth(3);
        hex.setStrokeLineJoin(StrokeLineJoin.BEVEL);
        hex.setSmooth(true);

        // Lighting Effekt
        Light.Distant light = new Light.Distant();
        light.setColor(Color.HONEYDEW);
        light.setAzimuth(25);
        light.setElevation(60);
        Lighting lighting = new Lighting();
        lighting.setLight(light);
        hex.setEffect(lighting);

        //Hover Effekt der einzelnen Tiles
        setOnMouseEntered(e -> hex.setStroke(Color.WHITE));
        setOnMouseExited(e -> hex.setStroke(Color.BLACK));
        getChildren().add(hex);
        setPrefSize(hexWidth, hexHeight);

        //Switch, to assign each tile with the right color
        hex.setFill(TileConversion.TileTypeToColor(tileType.getValue()));

        // GUI LOGIC, EVENTS TO FIRE ETC.
        // ---------------------------------------------------------------------------------------------------------------------------

        setOnMouseClicked(e -> {
            Handler.OnClick(x, y);
        });

        fieldTile.getOwnerProperty().addListener((observable, oldValue, newValue) -> {
            updateConstruction();
        });

        // We check if this is an already constructed tile
        updateConstruction();


    }

    private void update(int a, int b) {

    }

    private void updateConstruction() {
        if (fieldTile.isConstructible()) {
            FieldTileConstructible fieldTileConstructible = (FieldTileConstructible) fieldTile;
            if (fieldTileConstructible.getHasBuilding()) {
                setSettlement();
            }
        } else if (xCoordinate == 7 && yCoordinate == 1 || xCoordinate == 8 && yCoordinate == 12) {
            setFarm();
        } else if (xCoordinate == 15 && yCoordinate == 7 || xCoordinate == 2 && yCoordinate == 5) {
            setOasis();
        }
    }


        /**
         * Method to display and color the image of a player
         */
        private void setSettlement() {
            ImageView playerFigure = new ImageView();

            //Loading and display the image
            Image playerFigureOne = new Image("tombstone.png");
            playerFigure.setFitHeight(35);
            playerFigure.setFitWidth(35);
            playerFigure.setImage(playerFigureOne);

            //get the color of the Owner of the Field
            Color playerColor = owner.getValue().getColor();

            ColorAdjust colorAdjust = new ColorAdjust();

            //get hue, saturation, brightness value of playerColor
            double hue = MathUtils.MapValues((playerColor.getHue() + 180) % 360, 0, 360, -1, 1);
            double saturation = playerColor.getSaturation();
            double brightness = MathUtils.MapValues(playerColor.getBrightness(), 0, 1, -1, 0);

            //set hue, saturation, brightness value to colorAdjust
            colorAdjust.setHue(hue);
            colorAdjust.setSaturation(saturation);
            colorAdjust.setBrightness(brightness);

            //setEffect of colorAdjust to playerFigure (ImageView of playerFigureOne)
            playerFigure.setEffect(colorAdjust);

            getChildren().add(playerFigure);

        }

        private void setFarm(){
            ImageView farmFigure = new ImageView();
            farmFigure.setFitHeight(35);
            farmFigure.setFitWidth(35);
            Image farm = new Image("farm-building.png");
            farmFigure.setImage(farm);
            getChildren().add(farmFigure);
        }

        private void setOasis(){
            ImageView oasisFigure = new ImageView();
            oasisFigure.setFitHeight(35);
            oasisFigure.setFitWidth(35);
            Image oasis = new Image("oase-mushroom.png");
            oasisFigure.setImage(oasis);
            getChildren().add(oasisFigure);
        }



            public TileType getTileType () {
                return tileType.getValue();
            }


        }


