package com.Example.id;

public class Car implements Vehicle {
private DatabaseOperations databaseOperations ;
private String brand ;
public Car(DatabaseOperations databaseOperations , String brand){
    this.databaseOperations =databaseOperations;
    this.brand = brand ;
}


    @Override
    public void SaveDataDatabese() {
    databaseOperations.insretItemIntodb("BMW");

    }

}