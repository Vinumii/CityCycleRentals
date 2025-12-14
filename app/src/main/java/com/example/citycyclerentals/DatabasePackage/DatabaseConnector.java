package com.example.citycyclerentals.DatabasePackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseConnector extends SQLiteOpenHelper {
    public DatabaseConnector (Context context) {super(context, "CityCycleRentalsDatabase",null,1);}

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE RegisteredUsers (UserID INTEGER PRIMARY KEY AUTOINCREMENT,ProfilePicture BLOB, UserFullName VARCHAR, UserEmail VARCHAR, UserPassword VARCHAR)");
        db.execSQL("CREATE TABLE RentalStations (RentalStationID INTEGER PRIMARY KEY AUTOINCREMENT, RentalStation VARCHAR)");
        db.execSQL("CREATE TABLE Cycles (CycleID INTEGER PRIMARY KEY AUTOINCREMENT, CycleName VARCHAR, CycleDescription VARCHAR, CyclePrice DOUBLE, CycleImage BLOB, CycleType VARCHAR, RentalStationID INTEGER, FOREIGN KEY (RentalStationID) REFERENCES RentalStations(RentalStationID))");
        db.execSQL("CREATE TABLE CycleDetails (CycleDetailID INTEGER, CycleID INTEGER, CycleDetail VARCHAR, FOREIGN KEY (CycleID) REFERENCES Cycles(CycleID))");
        db.execSQL("CREATE TABLE CycleRentalSlots (CycleRentalSlotID INTEGER PRIMARY KEY AUTOINCREMENT, CycleRentalSlot VARCHAR)");
        db.execSQL("CREATE TABLE Promotions (PromotionID INTEGER PRIMARY KEY AUTOINCREMENT, PromotionType VARCHAR, PromotionTitle VARCHAR, PromotionDescription VARCHAR, PromotionImage BLOB)");
        db.execSQL("CREATE TABLE CycleRentals (CycleRentalID INTEGER PRIMARY KEY AUTOINCREMENT, UserID INTEGER, CycleID INTEGER, CycleReservedDate DATE, CycleRentalPlacedDate DATE DEFAULT CURRENT_DATE, CycleRentalSlotID INTEGER, CycleReservingStatus VARCHAR DEFAULT 'Booked', FOREIGN KEY (UserID) REFERENCES RegisteredUsers(UserID), FOREIGN KEY (CycleID) REFERENCES Cycles(CycleID), FOREIGN KEY (CycleRentalSlotID) REFERENCES CycleRentalSlots(CycleRentalSlotID))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}