package com.Example.id;

public class Plane implements Vehicle {
    private DatabaseOperations databaseOperations ;
    private String brand ;
    public Plane(DatabaseOperations databaseOperations , String brand){
        this.databaseOperations = databaseOperations ;
        this.brand = brand ;
    }




    @Override
    public void SaveDataDatabese() {
    databaseOperations.insretItemIntodb("toyota");



    }
}
