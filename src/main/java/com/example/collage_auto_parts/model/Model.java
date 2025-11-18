package com.example.collage_auto_parts.model;

import java.io.Serializable;

public class Model  implements Serializable {
    public String make;
    public String model;

    public Model(String make, String model){
        this.make = make;
        this.model = model;
    }
    public String getModel(){return this.model;}
    public String getMake(){return this.make;}
}
