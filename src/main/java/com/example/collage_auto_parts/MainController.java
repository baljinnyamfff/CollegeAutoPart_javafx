package com.example.collage_auto_parts;

import com.example.collage_auto_parts.model.Part;
import com.sun.source.tree.Tree;
import javafx.application.Platform;
import javafx.beans.property.Property;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;

import java.awt.*;
import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;



public class MainController implements Initializable {

    @FXML
    TreeView<String> trvPartIdentification;
    @FXML
    List<TreeItem<String>> years;
    @FXML
    List<TreeItem<String>> models;
    @FXML
    TableView<Part> tvAvailableParts;
    @FXML
    TableColumn<Part, Integer> tcAvailablePartNumber;
    @FXML
    TableColumn<Part, String> tcAvailablePartName;
    @FXML
    TableColumn<Part, Double> tcAvailableUnitPrice;
    @FXML
    TableView<Part> tvSelectedParts;
    @FXML
    TableColumn<Part, Double> tcSelectedUnitPrice;
    @FXML
    TableColumn<Part, String> tcSelectedPartName;
    @FXML
    TableColumn<Part, Integer> tcSelectedPartNumber;
    @FXML
    TableColumn<Integer, Integer> tcSelectedQty;
    @FXML
    TableColumn<Part, Double> tcSelectedSubTotal;
    @FXML
    TextField tfQty;
    @FXML
    TextField tfPartName;
    @FXML
    TextField tfPartNumber;
    @FXML
    TextField tfUnitPrice;
    @FXML
    TextField tfSubTotal;
    @FXML
    TextField tfOrderTotal;
    @FXML
    TextField tfPartsTotal;
    @FXML
    TextField tfTaxAmount;

    private Part chosenPart;
    double total = 0.0;
    double taxRate = 7.75;
    @Override
    public void initialize(URL location, ResourceBundle resourceBundle){
        AppState.setParts(FileService.loadParts());
        tcAvailablePartNumber.setCellValueFactory(new PropertyValueFactory<>("partNumber"));
        tcAvailablePartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        tcAvailableUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        tvAvailableParts.setItems(AppState.getParts());

        tcSelectedPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        tcSelectedPartNumber.setCellValueFactory(new PropertyValueFactory<>("partNumber"));
        tcSelectedUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        tcSelectedQty.setCellValueFactory(cellData -> {
            int qty = Integer.parseInt(tfQty.getText());
            return new ReadOnlyObjectWrapper<>(qty);
        });
        tcSelectedSubTotal.setCellValueFactory( cellData ->{
            double up = Double.parseDouble(tfUnitPrice.getText());
            int qty = Integer.parseInt(tfQty.getText());
            double st = up * qty;
            return new ReadOnlyObjectWrapper<>(st);
        });

        tvAvailableParts.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                tfPartNumber.setText(newSelection.getPartNumber() + "");
                tfPartName.setText(newSelection.getPartName());
                tfUnitPrice.setText(newSelection.getUnitPrice() + "");
                chosenPart = newSelection;
                tfQty.setText("0");
                tfSubTotal.setText("0.0");
            }
        });
        trvPartIdentification.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                String selectedItem = newSelection.getValue();
                TreeItem<String> parent = newSelection.getParent();

                // Root node selected - show all parts
                if (selectedItem.equals("CollegeAutoParts")) {
                    tvAvailableParts.setItems(AppState.getParts());
                }
                // Year node selected - filter by year
                else if (parent != null && parent.getValue().equals("CollegeAutoParts")) {
                    String year = selectedItem;
                    ObservableList<Part> filteredParts = FXCollections.observableArrayList();
                    for (Part part : AppState.getParts()) {
                        if (String.valueOf(part.getYear()).equals(year)) {
                            filteredParts.add(part);
                        }
                    }
                    tvAvailableParts.setItems(filteredParts);
                }
                // Model node selected - filter by year and model
                else if (parent != null && parent.getParent() != null &&
                        parent.getParent().getValue().equals("CollegeAutoParts")) {
                    String model = selectedItem;
                    String year = parent.getValue();
                    ObservableList<Part> filteredParts = FXCollections.observableArrayList();
                    for (Part part : AppState.getParts()) {
                        if (String.valueOf(part.getYear()).equals(year) &&
                                part.getModel().equals(model)) {
                            filteredParts.add(part);
                        }
                    }
                    tvAvailableParts.setItems(filteredParts);
                }
                // Part node selected - filter by year, model, and part name
                else {
                    String partName = selectedItem;
                    String model = parent.getValue();
                    String year = parent.getParent().getValue();
                    ObservableList<Part> filteredParts = FXCollections.observableArrayList();
                    for (Part part : AppState.getParts()) {
                        if (String.valueOf(part.getYear()).equals(year) &&
                                part.getModel().equals(model) &&
                                part.getPartName().equals(partName)) {
                            filteredParts.add(part);
                        }
                    }
                    tvAvailableParts.setItems(filteredParts);
                }
            }
        });
        tfQty.textProperty().addListener((observable, oldValue, newValue) -> {
           try{
               if(!tfQty.getText().equals("")){
                   double up = Double.parseDouble(tfUnitPrice.getText());
                   double qty = Double.parseDouble(newValue);
                   tfSubTotal.setText((up * qty) + "");
               }else{
                   tfSubTotal.setText("0.0");
               }
           }catch(Exception e){
           }
        });
        TreeItem<String> root = new TreeItem<>("CollegeAutoParts");
        root.setExpanded(true);
        Map<Integer, TreeItem<String>> yearMap = new HashMap<>();
        Map<String, Map<String, TreeItem<String>>> modelMap = new HashMap<>();

        for (Part p : AppState.getParts()) {
            int year = p.getYear();
            String model = p.getModel();
            String partName = p.getPartName();

            TreeItem<String> yearNode = yearMap.get(year);
            if (yearNode == null) {
                yearNode = new TreeItem<>(String.valueOf(year));
                yearNode.setExpanded(true);
                yearMap.put(year, yearNode);
                modelMap.put(String.valueOf(year), new HashMap<>());
                root.getChildren().add(yearNode);
            }

            Map<String, TreeItem<String>> modelsForYear = modelMap.get(String.valueOf(year));

            TreeItem<String> modelNode = modelsForYear.get(model);
            if (modelNode == null) {
                modelNode = new TreeItem<>(model);
                modelNode.setExpanded(true);
                modelsForYear.put(model, modelNode);
                yearNode.getChildren().add(modelNode);
            }

            TreeItem<String> partNode = new TreeItem<>(partName);
            modelNode.getChildren().add(partNode);
        }
        trvPartIdentification.setRoot(root);
    }
    @FXML
    public void tfQtyCLick(){
        if(tfQty.getText().equals("0")){
            tfQty.setText("");
        }
    }
    @FXML
    private void btnAutoParts_Click() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("auto_parts.fxml"));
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
    public void btnAddSelectClick(){
        if(Integer.parseInt(tfQty.getText()) < 1){
            alert("Please enter quantity");
        }else {
            tvSelectedParts.getItems().add(chosenPart);
            total += Double.parseDouble(tfSubTotal.getText());
            double taxAmount = total * taxRate/100;
            double orderTotal = total + taxAmount;
            taxAmount = Math.floor(taxAmount * 100) / 100.0;
            orderTotal = Math.floor(orderTotal * 100) / 100.0;
            total = Math.floor(total * 100) / 100.0;
            tfTaxAmount.setText(Double.toString(taxAmount));
            tfOrderTotal.setText(Double.toString(orderTotal));
            tfPartsTotal.setText(Double.toString(total));
//            alert(total + "");
        }
    }
    @FXML
    void closeApp() {
        Platform.exit();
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