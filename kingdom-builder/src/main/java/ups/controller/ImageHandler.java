package ups.controller;

import javafx.scene.image.Image;

import java.util.HashMap;
import java.util.Map;

/**
 * Class to handle images
 * Images will be loaded when gui is launched
 *
 */
public class ImageHandler {

    private static ImageHandler instance;
    private final Map<String, Image> imgs = new HashMap<>();

    private ImageHandler() {

        //hardcoding bc of NullPointerException
        getImage("ups-forest");
        getImage("ups-flowers");
        getImage("ups-canyon");
        getImage("ups-desert");
        getImage("ups-grass");

        getImage("kb-fisher");
        getImage("kb-hermit");
        getImage("kb-miner");
        getImage("kb-trader");

        getImage("kb-farmer");
        getImage("kb-knight");
        getImage("kb-lords");
        getImage("kb-explorer");
        getImage("kb-worker");

    }

    public static ImageHandler getInstance() {
        if (instance == null) {
            instance = new ImageHandler();
        }
        return instance;
    }

    /**
     * Load Images in background and add to hashmap
     * @param fileName String to identify Image
     */
    private void loadImage(String fileName) {
        //Image image = new Image(ImageHandler.class.getResource("/" + fileName + ".jpg").toExternalForm(), true);
        Image image = new Image(fileName + ".jpg");
        imgs.put(fileName, image);
    }

    /**
     * Method to load images from outside
     * @param fileKey String to identify Image
     * @return Image from HashMap
     */
    public Image getImage(String fileKey) {
        if(imgs.get(fileKey) == null) {
            loadImage(fileKey);
        }
        return imgs.get(fileKey);
    }
}
