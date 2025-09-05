/**
 * The main module of the ups application.
 */
module ups {
    requires javafx.controls;
    requires transitive javafx.graphics;

    requires org.testfx;
    requires java.sql;
    requires java.rmi;
    requires java.desktop;

    opens ups.network;
    opens ups.gui;
    opens ups.model;
    opens ups.controller;
}
