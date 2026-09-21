package linstezh.executionManagers;

import javafx.stage.Stage;
import linstezh.ui.controllers.RootController;

public interface SectionManager {
    void display();
    void loadNextScene();
    void concludeSection();
    Stage getPrimaryStage();
    String getSectionTitle();
    RootController getRootController();
}
