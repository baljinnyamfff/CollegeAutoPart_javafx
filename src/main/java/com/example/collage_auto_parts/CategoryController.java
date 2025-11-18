package com.example.collage_auto_parts;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class CategoryController implements Initializable {

    @FXML
    private TableView<String> tvCategory;
    @FXML
    private TableColumn<String, String> tcCategory;
    @FXML
    private TextField tfNewCategory;
    private ObservableList<String> categoryList;

    @Override
    public void initialize(URL location, ResourceBundle resourceBundle){
        List<String> loadedCategories = FileService.loadCategory();
        categoryList = FXCollections.observableList(loadedCategories);
        tcCategory.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()));
        tvCategory.setItems(categoryList);
    }
    @FXML
    public void onAddClick(){
        String newMake = tfNewCategory.getText().trim();
        if (!newMake.isEmpty() && !categoryList.contains(newMake)) {
            categoryList.add(newMake);
            FileService.saveCategory(new ArrayList<>(categoryList));
            tfNewCategory.clear();
        } else {
            System.out.print("Duplicate or Empty Please enter a unique, non-empty make.");
        }
    }
    @FXML
    public void onDeleteClick(){
        String selectedItem = tvCategory.getSelectionModel().getSelectedItem();
        categoryList.remove(selectedItem);
        FileService.deleteCategory(selectedItem);
    }
    @FXML
    void closeApp() {
        Stage stage = (Stage) tfNewCategory.getScene().getWindow();
        stage.close();
    }
}
