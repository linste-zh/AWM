package linstezh.ui.controllers;

import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import linstezh.ui.displayTools.FXMLUtilities;

public class RootController {
    @FXML
    private VBox root;

    @FXML
    private ScrollPane scrollPane;

    @FXML
    private VBox mainArea;

    /*@FXML
    private HeaderController headerController;*/

    @FXML
    private FooterController footerController;

    @FXML
    public void initialize() {
        mainArea.minHeightProperty().bind(scrollPane.heightProperty().subtract(2));
        mainArea.maxHeightProperty().bind(scrollPane.heightProperty().subtract(2));
        mainArea.minWidthProperty().bind(scrollPane.widthProperty());
        mainArea.maxWidthProperty().bind(scrollPane.widthProperty());
    }

    /*public HeaderController getHeader() {
        return headerController;
    }*/

    public FooterController getFooter() {
        return footerController;
    }


    public void setContent(Parent content) {
        mainArea.getChildren().setAll(content);
        if (content instanceof Region r) {
            r.prefWidthProperty().bind(mainArea.widthProperty());
            r.maxWidthProperty().bind(mainArea.widthProperty());
            r.minWidthProperty().bind(mainArea.widthProperty());
        }
        FXMLUtilities.applyProperties(root);
    }

    public ReadOnlyDoubleProperty contentWidthProperty() {
        return scrollPane.widthProperty();
    }

    public ReadOnlyDoubleProperty contentHeightProperty() {
        return scrollPane.heightProperty();
    }

}
