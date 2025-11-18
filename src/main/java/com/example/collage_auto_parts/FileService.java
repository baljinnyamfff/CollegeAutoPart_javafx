package com.example.collage_auto_parts;

import com.example.collage_auto_parts.model.Model;
import com.example.collage_auto_parts.model.Part;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import static java.lang.foreign.MemorySegment.NULL;

public class FileService {

    public static <T> void saveList(List<T> list, String filePath) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static <T> List<T> loadList(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (List<T>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void saveMakes(List<String> list){
        saveList(list, "makes.dat");
    }
    public static List<String> loadMakes(){
        return loadList("makes.dat");
    }
    public static void deleteMakes(String node){
        List<String> makes = loadMakes();
        if(makes.remove(node)){
            saveMakes(makes);
        }else{
            System.out.print("Make not found");
        }
    }

    public static void saveModels(List<Model> list){
        saveList(list, "models.dat");
    }
    public static List<Model> loadModels(){
        return loadList("models.dat");
    }

    public static List<Model> loadModelsByMake(String make){
        List<Model> models = loadModels();
        models.removeIf(m -> !m.getMake().equals(make));
        return models;
    }

    public static void deleteModels(Model node){
        List<Model> models = loadModels();
        if(models.remove(node)){
            saveModels(models);
        }else{
            System.out.print("Model not found");
        }
    }

    public static void saveCategory(List<String> list){
        saveList(list, "category.dat");
    }
    public static List<String> loadCategory(){
        return loadList("category.dat");
    }
    public static void deleteCategory(String node){
        List<String> categories = loadMakes();
        if(categories.remove(node)){
            saveMakes(categories);
        }else{
            System.out.print("Make not found");
        }
    }

    public static void saveParts(List<Part> list){
        saveList(new ArrayList<>(list), "parts.dat");
    }
    public static List<Part> loadParts(){
        return loadList("parts.dat");
    }
    public static Part deleteParts(Part node){
        List<Part> parts = loadParts();
        boolean removed = parts.removeIf(p -> p.getPartNumber() == node.getPartNumber());
        if(removed){
            saveParts(parts);
            return node;
        }else{
            System.out.print("Not found");
            return null;
        }
    }
}

