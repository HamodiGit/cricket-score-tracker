package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    private Label statusLabel;

    @FXML
    private Button clickButton;

    @FXML
    private void handleClick() {
        statusLabel.setText("Button clicked");
    }

    public void handleButtonClick(ActionEvent actionEvent) {

    }
}
