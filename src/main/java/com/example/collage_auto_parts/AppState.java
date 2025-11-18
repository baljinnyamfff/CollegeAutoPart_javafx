package com.example.collage_auto_parts;

import com.example.collage_auto_parts.model.Part;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class AppState {
    private static ObservableList<Part> parts =
            FXCollections.observableArrayList();

    public static ObservableList<Part> getParts() {
        return parts;
    }

    public static void setParts(List<Part> list) {
        parts.setAll(list);
    }
}
