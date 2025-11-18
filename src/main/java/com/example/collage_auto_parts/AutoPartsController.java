package com.example.collage_auto_parts;

import com.example.collage_auto_parts.model.Model;
import com.example.collage_auto_parts.model.Part;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class AutoPartsController implements Initializable {
    @FXML
    private Button btnVehiclesMakes;
    @FXML
    private ComboBox<String> cbMake;
    @FXML
    private ComboBox<String> cbCategory;
    @FXML
    private ComboBox<String> cbModel;
    @FXML
    private TextField tfPartNumber;
    @FXML
    private TextField tfYear;
    @FXML
    private TextField tfPartName;
    @FXML
    private TextField tfUnitPrice;
    @FXML private TableView<Part> tableViewAutoParts;
    @FXML private TableColumn<Part, String> tcPartNumber;
    @FXML private TableColumn<Part, Integer> tcYear;
    @FXML private TableColumn<Part, String> tcMake;
    @FXML private TableColumn<Part, String> tcModel;
    @FXML private TableColumn<Part, String> tcCategory;
    @FXML private TableColumn<Part, String> tcPartName;
    @FXML private TableColumn<Part, Double> tcUnitPrice;
    private ObservableList<Part> partList;

    @Override
    public void initialize(URL locaiton, ResourceBundle resourceBundle){

        List<String> makes = FileService.loadMakes();
        ObservableList<String> observableMakes = FXCollections.observableArrayList(makes);
        cbMake.setItems(observableMakes);

        List<String> categories = FileService.loadCategory();
        ObservableList<String> observableCategories = FXCollections.observableArrayList(categories);
        cbCategory.setItems(observableCategories);

        cbMake.setOnAction(event -> loadModelsForSelectedMake());

        tcPartNumber.setCellValueFactory(new PropertyValueFactory<>("partNumber"));
        tcYear.setCellValueFactory(new PropertyValueFactory<>("year"));
        tcMake.setCellValueFactory(new PropertyValueFactory<>("make"));
        tcModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        tcCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        tcPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        tcUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

        tableViewAutoParts.setItems(AppState.getParts());
    }

    @FXML
    private void loadModelsForSelectedMake() {
        String make = cbMake.getSelectionModel().getSelectedItem();
        if (make != null) {
            List<Model> models = FileService.loadModelsByMake(make);
            ObservableList<String> observableModels = FXCollections.observableArrayList();
            for (Model m : models) {
                observableModels.add(m.getModel());
            }
            cbModel.setItems(observableModels);
        } else {
            cbModel.getItems().clear();
        }
    }
    @FXML
    private void btnVehiclesMakes_Click() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("make.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Vehicle Makes");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void onAddClick() {
        Part newPart = new Part(
                Integer.parseInt(tfYear.getText()),
                cbMake.getSelectionModel().getSelectedItem(),
                cbModel.getSelectionModel().getSelectedItem(),
                cbCategory.getSelectionModel().getSelectedItem(),
                tfPartName.getText().toString(),
                Double.parseDouble(tfUnitPrice.getText())
        );
        AppState.getParts().add(newPart);
        FileService.saveParts(new ArrayList<>(AppState.getParts()));
    }

    @FXML
    public void onDeleteClick(){
        Part selectedPart = tableViewAutoParts.getSelectionModel().getSelectedItem();
        selectedPart = FileService.deleteParts(selectedPart);
        if(selectedPart != null){
            AppState.getParts().remove(selectedPart);
        }else{
            alert("Part Not found");
        }
    }
    @FXML
    private void btnVehiclesModels_Click() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("model.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Vehicle Makes");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void btnPartCategories_Click() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("category.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Vehicle Makes");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void closeApp() {
        Stage stage = (Stage) btnVehiclesMakes.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void alert(String error){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText("");
        alert.setContentText(error);
        alert.showAndWait();
    }
}
