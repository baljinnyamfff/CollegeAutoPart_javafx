package com.example.collage_auto_parts;

import com.example.collage_auto_parts.model.Part;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class MakeController implements Initializable {
    @FXML
    private TableView<String> tableViewMake;
    @FXML
    private TableColumn<String, String> tableColumnMake;
    @FXML
    private TextField tfNewMake;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnDelete;

    private ObservableList<String> makeList;


    @Override
    public void initialize(URL location, ResourceBundle resourceBundle){
        List<String> loadedMakes = FileService.loadMakes();
        makeList = FXCollections.observableArrayList(loadedMakes);

        tableColumnMake.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()));

        tableViewMake.setItems(makeList);
    }
    @FXML
    public void onAddClick() {
        String newMake = tfNewMake.getText().trim();
        if (!newMake.isEmpty() && !makeList.contains(newMake)) {
            makeList.add(newMake);
            FileService.saveMakes(new ArrayList<>(makeList));
            tfNewMake.clear();
        } else {
            System.out.print("Duplicate or Empty Please enter a unique, non-empty make.");
        }
    }
    @FXML
    public void onDeleteClick(){
        String selectedItem = tableViewMake.getSelectionModel().getSelectedItem();
        makeList.remove(selectedItem);
        FileService.deleteMakes(selectedItem);
    }
    @FXML
    void closeApp() {
        Stage stage = (Stage) tfNewMake.getScene().getWindow();
        stage.close();
    }
}
