package com.example.collage_auto_parts;

import com.example.collage_auto_parts.model.Model;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ModelController implements Initializable {
    private ObservableList<Model> modelList;
    @FXML
    private TableView<Model> tvModels;
    @FXML
    private TableColumn<String, String> tcModel;
    @FXML
    private TableColumn<String, String> tcMake;
    @FXML
    private ComboBox<String> cbMake;
    @FXML
    private TextField tfNewModel;

    @Override
    public void initialize(URL location, ResourceBundle resourceBundle){
        List<String> makes = FileService.loadMakes();
        ObservableList<String> observableMakes = FXCollections.observableArrayList(makes);
        cbMake.setItems(observableMakes);

        List<Model> loadedModels = FileService.loadModels();
        modelList = FXCollections.observableArrayList(loadedModels);

        tcModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        tcMake.setCellValueFactory(new PropertyValueFactory<>("make"));

        tvModels.setItems(modelList);
    }
    @FXML
    public void onAddClick() {
        String make = cbMake.getSelectionModel().getSelectedItem();
        String model = tfNewModel.getText().toString();
        Model newModel = new Model(make, model);
        modelList.add(newModel);
        FileService.saveModels(new ArrayList<>(modelList));
    }
    @FXML
    public void onDeleteClick(){
        Model selectedNode = tvModels.getSelectionModel().getSelectedItem();
        modelList.remove(selectedNode);
        FileService.deleteModels(selectedNode);
    }
    @FXML
    void closeApp() {
        Stage stage = (Stage) tfNewModel.getScene().getWindow();
        stage.close();
    }
}
