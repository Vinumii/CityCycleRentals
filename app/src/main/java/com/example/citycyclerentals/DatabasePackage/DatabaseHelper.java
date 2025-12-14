package com.example.citycyclerentals.DatabasePackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import android.widget.Toast;

import com.example.citycyclerentals.Classes.*;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Vector;

public class DatabaseHelper {
    private Context context;
    private SQLiteDatabase database;
    private ByteArrayOutputStream byteArrayOutputStream;
    private byte [] convert_image_into_bytes;

    public DatabaseHelper (Context context) {this.context = context;}
    public DatabaseHelper OpenDB() {
        DatabaseConnector databaseConnector = new DatabaseConnector(context);
        database = databaseConnector.getWritableDatabase();
        return this;
    }

    // Get readable database instance
    public SQLiteDatabase getReadableDB() {
        if (database == null || !database.isOpen()) {
            DatabaseConnector databaseConnector = new DatabaseConnector(context);
            database = databaseConnector.getReadableDatabase();
        }
        return database;
    }

    public void deleteDatabase(Context context) {
        context.deleteDatabase("CityCycleRentalsDatabase");
    }

    public boolean RegisterUser (UserClass userClass) {
        Bitmap imagetostorebitmap = userClass.getProfileImage();
        byteArrayOutputStream = new ByteArrayOutputStream();
        imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        try {
            ContentValues values = new ContentValues();
            values.put("ProfilePicture", convert_image_into_bytes);
            values.put("UserFullName",userClass.getUserFullName());
            values.put("UserEmail",userClass.getUserEmail());
            values.put("UserPassword",userClass.getUserPassword());
            long rowId = database.insert("RegisteredUsers", null, values);
            if (rowId != -1) {
                return true;
            } else {
                return false;
            }
        }
        catch (Exception e) {
            Toast.makeText(context.getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
            return false;
        }
    }

    public int validateLogin(UserClass userClass) {
        int UserID = 0;
        try{
            Log.d("User",userClass.getUserEmail());
            Log.d("User",userClass.getUserPassword());
            Cursor cursor= database.rawQuery("Select * from RegisteredUsers where UserEmail='"+userClass.getUserEmail()+"' and UserPassword='"+userClass.getUserPassword()+"'",null);
            if(cursor.moveToFirst()){
                UserID=cursor.getInt(0);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return UserID;
    }

    public boolean CheckUserExists(String Email){
        boolean isexist = false;
        try{
            Cursor cursor = database.rawQuery("Select * from RegisteredUsers where UserEmail='" + Email + "'", null);
            if (cursor.moveToFirst()) {
                isexist = true;
            }
            cursor.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return isexist;
    }

    public boolean CheckRentalStationExists(String rentalStation){
        boolean isexist = false;
        try{
            Cursor cursor = database.rawQuery("Select * from RentalStations where RentalStation='" + rentalStation + "'", null);
            if (cursor.moveToFirst()) {
                isexist = true;
            }
            cursor.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return isexist;
    }

    public boolean addRentalStation(RentalStationClass rentalStationClass) {
        boolean addstatus = false;
        try {
            ContentValues values = new ContentValues();
            values.put("RentalStation", rentalStationClass.getRentalStation());
            long rowId = database.insert("RentalStations", null, values);
            if (rowId != -1) {
                addstatus = true;
            }
        }catch (Exception c){
            c.printStackTrace();
        }
        return addstatus;
    }

    public RentalStationClass getRentalStationDetails(int rentalStationID) {
        Cursor cursor = database.rawQuery("Select * from RentalStations where RentalStationID=" + rentalStationID, null);
        RentalStationClass rentalStationClass = new RentalStationClass();
        if (cursor.moveToFirst()) {
            rentalStationClass.setRentalStation(cursor.getString(1));
        }
        cursor.close();
        return rentalStationClass;
    }

    public boolean isRentalStationDuplicate(int rentalStationID, String rentalStation) {
        boolean isDuplicate = false;
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM RentalStations WHERE RentalStation = ? AND RentalStationID != ?";
            cursor = database.rawQuery(query, new String[]{rentalStation, String.valueOf(rentalStationID)});
            if (cursor.moveToFirst()) {
                isDuplicate = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return isDuplicate;
    }

    public boolean updateRentalStation(RentalStationClass rentalStationClass, int rentalStationID) {
        boolean updatestatus = false;
        try {
            ContentValues values = new ContentValues();
            values.put("RentalStation", rentalStationClass.getRentalStation());
            long rowId = database.update("RentalStations", values, "RentalStationID=" +rentalStationID, null);
            if (rowId != -1) {
                updatestatus = true;
            }
        }catch (Exception c){
            c.printStackTrace();
        }
        return updatestatus;
    }

    public List<RentalStationClass> getRentalStations() {
        List<RentalStationClass> rentalStationClassList = new Vector<>();
        try{
            Cursor cursor = database.rawQuery("SELECT * FROM RentalStations", null);
            if (cursor.moveToFirst()) {
                do {
                    RentalStationClass rentalStationClass = new RentalStationClass();
                    rentalStationClass.setRentalStationID(cursor.getInt(0));
                    rentalStationClass.setRentalStation(cursor.getString(1));
                    rentalStationClassList.add(rentalStationClass);
                } while (cursor.moveToNext());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return rentalStationClassList;
    }

    public List<RentalStationClass> get_rental_stations_for_admin() {
        List<RentalStationClass> rentalStationClassList = new ArrayList<>();
        Cursor cursor = database.rawQuery("Select * from RentalStations", null);
        if (cursor.moveToFirst()) {
            do {
                RentalStationClass rentalStationClass = new RentalStationClass();
                rentalStationClass.setRentalStationID(cursor.getInt(0));
                rentalStationClass.setRentalStation(cursor.getString(1));
                rentalStationClassList.add(rentalStationClass);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return rentalStationClassList;
    }

    public String getRentalStation(int rentalStationID) {
        String rentalStation = "";
        try{
            Cursor cursor= database.rawQuery("Select * from RentalStations where RentalStationID="+rentalStationID,null);
            if(cursor.moveToFirst()){
                rentalStation=cursor.getString(1);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return rentalStation;
    }

    public boolean isAtLeastOneRentalStationAdded() {
        boolean exists = false;
        try {
            String query = "SELECT COUNT(*) FROM RentalStations";
            Cursor cursor = database.rawQuery(query, null);

            // Check if there are records
            if (cursor.moveToFirst()) {
                int count = cursor.getInt(0);
                exists = count > 0; // If count > 0, at least one record exists
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }




























    public List<CycleClass> get_cycles_for_admin() {
        List<CycleClass> cycleClassList = new ArrayList<>();
        Cursor cursor = database.rawQuery("Select * from Cycles", null);
        if (cursor.moveToFirst()) {
            do {
                CycleClass cycleClass = new CycleClass();
                cycleClass.setCycleID(cursor.getInt(0));
                cycleClass.setCycleName(cursor.getString(1));
                cycleClass.setCycleDescription(cursor.getString(2));
                cycleClass.setCyclePrice(cursor.getDouble(3));
                byte[] imageByte = cursor.getBlob(4);
                if (imageByte != (null) && imageByte.length > 0) {
                    Bitmap image = BitmapFactory.decodeByteArray(imageByte, 0, imageByte.length);
                    cycleClass.setCycleImage(image);
                }
                cycleClass.setCycleType(cursor.getString(5));
                cycleClass.setRentalStationID(cursor.getInt(6));
                cycleClassList.add(cycleClass);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return cycleClassList;
    }

    public int add_new_cycle(CycleClass cycleClass) {
        int CycleID = -1;
        int maxsize = 1024 * 1024;
        Bitmap imagetostorebitmap = cycleClass.getCycleImage();
        byteArrayOutputStream = new ByteArrayOutputStream();
        imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        if (convert_image_into_bytes.length > maxsize) {
            byteArrayOutputStream.reset();
            imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 50, byteArrayOutputStream);
            convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        }
        try {
            ContentValues values = new ContentValues();
            values.put("CycleName", cycleClass.getCycleName());
            values.put("CycleDescription", cycleClass.getCycleDescription());
            values.put("CyclePrice", cycleClass.getCyclePrice());
            values.put("CycleImage", convert_image_into_bytes);
            values.put("CycleType", cycleClass.getCycleType());
            values.put("RentalStationID", cycleClass.getRentalStationID());
            long rowID = database.insert("Cycles", null, values);
            if (rowID != -1) {
                CycleID = (int) rowID;
            }
        } catch (Exception c) {
            c.printStackTrace();
            Toast.makeText(context, c.getMessage(), Toast.LENGTH_SHORT).show();
        }
        return CycleID;
    }

    public boolean CheckCycleNameExists(String cycleName){
        boolean isexist = false;
        try{
            Cursor cursor = database.rawQuery("Select * from Cycles where CycleName='" + cycleName + "'", null);
            if (cursor.moveToFirst()) {
                isexist = true;
            }
            cursor.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return isexist;
    }

    public boolean addCycleDetails(List<CycleDetailsClass> cycleDetailsClassList, int CycleID) {
        int CycleDetailID = 1;
        boolean insertdetailstatus = true;
        try {
            for (int i = 0; i < cycleDetailsClassList.size(); i++) {
                ContentValues values = new ContentValues();
                values.put("CycleID", CycleID);
                values.put("CycleDetailID", CycleDetailID);
                values.put("CycleDetail", cycleDetailsClassList.get(i).getCycleDetail());
                long result = database.insert("CycleDetails", null, values);
                if (result == -1) {
                    insertdetailstatus = false;
                    break;
                }
                CycleDetailID++;
            }
        } catch (Exception e) {
            e.printStackTrace();
            insertdetailstatus = false;
        }
        return insertdetailstatus;
    }

    public CycleClass getCycleDetails(int CycleID) {
        Cursor cursor = database.rawQuery("Select * from Cycles where CycleID=" + CycleID, null);
        CycleClass cycleClass = new CycleClass();
        if (cursor.moveToFirst()) {
            cycleClass.setCycleName(cursor.getString(1));
            cycleClass.setCycleDescription(cursor.getString(2));
            cycleClass.setCyclePrice(cursor.getInt(3));
            byte[] image_cycle = cursor.getBlob(4);
            if (image_cycle != (null) && image_cycle.length > 0) {
                Bitmap cycle_image = BitmapFactory.decodeByteArray(image_cycle, 0, image_cycle.length);
                cycleClass.setCycleImage(cycle_image);
            }
            cycleClass.setCycleType(cursor.getString(5));
            cycleClass.setRentalStationID(cursor.getInt(6));
        }
        cursor.close();
        return cycleClass;
    }

    public List<CycleDetailsClass> getCycleDetailsDetails(int CycleID) {
        List<CycleDetailsClass> cycleDetailsClassList = new ArrayList<>();
        Cursor cursor = database.rawQuery("Select * from CycleDetails where CycleID=" + CycleID, null);
        if (cursor.moveToFirst()) {
            do {
                CycleDetailsClass cycleDetailsClass = new CycleDetailsClass();
                cycleDetailsClass.setCycleDetail(cursor.getString(2));
                cycleDetailsClassList.add(cycleDetailsClass);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return cycleDetailsClassList;
    }

    public boolean updateCycle(CycleClass cycleClass, int CycleID) {
        boolean updatestatus = false;
        int maxsize = 1024 * 1024;
        Bitmap imagetostorebitmap = cycleClass.getCycleImage();
        byteArrayOutputStream = new ByteArrayOutputStream();
        imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        if (convert_image_into_bytes.length > maxsize) {
            byteArrayOutputStream.reset();
            imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 50, byteArrayOutputStream);
            convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        }
        try {
            ContentValues values = new ContentValues();
            values.put("CycleName", cycleClass.getCycleName());
            values.put("CycleDescription", cycleClass.getCycleDescription());
            values.put("CyclePrice", cycleClass.getCyclePrice());
            values.put("CycleImage", convert_image_into_bytes);
            values.put("CycleType", cycleClass.getCycleType());
            values.put("RentalStationID", cycleClass.getRentalStationID());
            long rowID = database.update("Cycles", values, "CycleID=" + CycleID, null);
            if (rowID != -1) {
                updatestatus = true;
            }
        } catch (Exception c) {
            c.printStackTrace();
            Toast.makeText(context, c.getMessage(), Toast.LENGTH_SHORT).show();
        }
        return updatestatus;
    }

    public boolean updateCycleDetails(List<CycleDetailsClass> cycleDetailsClassList, int CycleID) {
        boolean updateingredientstatus = true;
        database.delete("CycleDetails", "CycleID=" + CycleID, null);
        int CycleDetailID = 1;
        try {
            for (CycleDetailsClass cycleDetailsClass : cycleDetailsClassList) {
                ContentValues values = new ContentValues();
                values.put("CycleID", CycleID);
                values.put("CycleDetailID", CycleDetailID);
                values.put("CycleDetail", cycleDetailsClass.getCycleDetail());
                long result = database.insert("CycleDetails", null, values);
                if (result == -1) {
                    updateingredientstatus = false;
                    break;
                }
                CycleDetailID++;
            }
        } catch (Exception e) {
            e.printStackTrace();
            updateingredientstatus = false;
        }
        return updateingredientstatus;
    }

    public boolean isCycleNameDuplicate(int cycleID, String cycleName) {
        boolean isDuplicate = false;
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM Cycles WHERE CycleName = ? AND CycleID != ?";
            cursor = database.rawQuery(query, new String[]{cycleName, String.valueOf(cycleID)});
            if (cursor.moveToFirst()) {
                isDuplicate = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return isDuplicate;
    }















    

    public boolean addPromotion(PromotionClass promotionClass) {
        boolean addstatus = false;
        int maxsize = 1024 * 1024;
        Bitmap imagetostorebitmap = promotionClass.getPromotionImage();
        byteArrayOutputStream = new ByteArrayOutputStream();
        imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        if (convert_image_into_bytes.length > maxsize) {
            byteArrayOutputStream.reset();
            imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 50, byteArrayOutputStream);
            convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        }
        try {
            ContentValues values = new ContentValues();
            values.put("PromotionType", promotionClass.getPromotionType());
            values.put("PromotionTitle", promotionClass.getPromotionTitle());
            values.put("PromotionDescription", promotionClass.getPromotionDescription());
            values.put("PromotionImage", convert_image_into_bytes);
            long rowId = database.insert("Promotions", null, values);
            if (rowId != -1) {
                addstatus = true;
            }
        }catch (Exception c){
            c.printStackTrace();
        }
        return addstatus;
    }

    public boolean CheckPromotionExists(String promotionTitle){
        boolean isexist = false;
        try{
            Cursor cursor = database.rawQuery("Select * from Promotions where PromotionTitle='" + promotionTitle + "'", null);
            if (cursor.moveToFirst()) {
                isexist = true;
            }
            cursor.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return isexist;
    }

    public boolean deletePromotionItem(int promotionID) {
        try {
            database.execSQL("Delete from Promotions where PromotionID=" + promotionID);
            return true;
        } catch (Exception c) {
            c.printStackTrace();
            return false;
        }
    }

    public List<PromotionClass> get_promotion_items_for_admin() {
        List<PromotionClass> promotionClassList = new ArrayList<>();
        Cursor cursor = database.rawQuery("Select * from Promotions", null);
        if (cursor.moveToFirst()) {
            do {
                PromotionClass promotionClass = new PromotionClass();
                promotionClass.setPromotionID(cursor.getInt(0));
                promotionClass.setPromotionType(cursor.getString(1));
                promotionClass.setPromotionTitle(cursor.getString(2));
                promotionClass.setPromotionDescription(cursor.getString(3));
                byte[] imageByte = cursor.getBlob(4);
                if (imageByte != (null) && imageByte.length > 0) {
                    Bitmap image = BitmapFactory.decodeByteArray(imageByte, 0, imageByte.length);
                    promotionClass.setPromotionImage(image);
                }
                promotionClassList.add(promotionClass);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return promotionClassList;
    }

    public PromotionClass getPromotionDetails(int promotionID) {
        Cursor cursor = database.rawQuery("Select * from Promotions where PromotionID=" + promotionID, null);
        PromotionClass promotionClass = new PromotionClass();
        if (cursor.moveToFirst()) {

            byte[] image_promotion = cursor.getBlob(4);
            if (image_promotion != (null) && image_promotion.length > 0) {
                Bitmap promotion_image = BitmapFactory.decodeByteArray(image_promotion, 0, image_promotion.length);
                promotionClass.setPromotionImage(promotion_image);
            }
            promotionClass.setPromotionType(cursor.getString(1));
            promotionClass.setPromotionTitle(cursor.getString(2));
            promotionClass.setPromotionDescription(cursor.getString(3));
        }
        cursor.close();
        return promotionClass;
    }

    public boolean isPromotionTitleDuplicate(int promotionID, String promotionTitle) {
        boolean isDuplicate = false;
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM Promotions WHERE PromotionTitle = ? AND PromotionID != ?";
            cursor = database.rawQuery(query, new String[]{promotionTitle, String.valueOf(promotionID)});
            if (cursor.moveToFirst()) {
                isDuplicate = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return isDuplicate;
    }

    public boolean updatePromotion(PromotionClass promotionClass, int promotionID) {
        boolean updatestatus = false;
        Bitmap imagetostorebitmap = promotionClass.getPromotionImage();
        byteArrayOutputStream = new ByteArrayOutputStream();
        imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        try {
            ContentValues values = new ContentValues();
            values.put("PromotionType", promotionClass.getPromotionType());
            values.put("PromotionTitle",promotionClass.getPromotionTitle());
            values.put("PromotionDescription",promotionClass.getPromotionDescription());
            values.put("PromotionImage",convert_image_into_bytes);
            long rowId = database.update("Promotions", values, "PromotionID=" +promotionID, null);
            if (rowId != -1) {
                updatestatus = true;
            }
        }catch (Exception c){
            c.printStackTrace();
        }
        return updatestatus;
    }















    public boolean addCycleRentalSlot(CycleRentalSlotClass rentalStationClass) {
        boolean addstatus = false;
        try {
            ContentValues values = new ContentValues();
            values.put("CycleRentalSlot", rentalStationClass.getCycleRentalSlot());
            long rowId = database.insert("CycleRentalSlots", null, values);
            if (rowId != -1) {
                addstatus = true;
            }
        }catch (Exception c){
            c.printStackTrace();
        }
        return addstatus;
    }

    public boolean isCycleRentalSlotAlreadyAdded() {
        boolean exists = false;
        try {
            String query = "SELECT COUNT(*) FROM CycleRentalSlots";
            Cursor cursor = database.rawQuery(query, null);

            // Check if there are records
            if (cursor.moveToFirst()) {
                int count = cursor.getInt(0);
                exists = count > 0; // If count > 0, at least one record exists
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }

    public List<CycleRentalSlotClass> getAllCycleRentalSlots() {
        List<CycleRentalSlotClass> rentalSlots = new ArrayList<>();
        Cursor cursor = database.rawQuery("SELECT * FROM CycleRentalSlots", null);

        if (cursor.moveToFirst()) {
            do {
                CycleRentalSlotClass cycleRentalSlotClass = new CycleRentalSlotClass();
                cycleRentalSlotClass.setCycleRentalSlotID(cursor.getInt(0)); // Set ID (first column)
                cycleRentalSlotClass.setCycleRentalSlot(cursor.getString(1));
                rentalSlots.add(cycleRentalSlotClass);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return rentalSlots;
    }

    public String getRentalForSlotCycle(int rentalSlotID) {
        SQLiteDatabase db = this.getReadableDB();
        Cursor cursor = db.rawQuery("SELECT CycleRentalSlot FROM CycleRentalSlots WHERE CycleRentalSlotID = ?", new String[]{String.valueOf(rentalSlotID)});
        if (cursor != null && cursor.moveToFirst()) {
            String rental = cursor.getString(0);
            cursor.close();
            return rental;
        }
        return null; // Return null if no rental found
    }

    public List<Integer> getAllRentalSlotsCycle() {
        List<Integer> rentalSlotIDs = new ArrayList<>();
        Cursor cursor = null;
        try {
            // Query to fetch all rental slots
            String query = "SELECT CycleRentalSlotID FROM CycleRentalSlots";
            cursor = database.rawQuery(query, null);
            if (cursor.moveToFirst()) {
                do {
                    rentalSlotIDs.add(cursor.getInt(0));
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return rentalSlotIDs;
    }

    public List<Integer> getBookedRentalSlotsCycle(String selectedDate, int cycleID) {
        List<Integer> bookedRentalSlots = new ArrayList<>();
        Cursor cursor = null;
        try {
            // Use the getReadableDB method to access the database
            SQLiteDatabase db = getReadableDB();
            String query = "SELECT CycleRentalSlotID FROM CycleRentals WHERE CycleReservingStatus = 'Booked' AND CycleReservedDate = ? AND CycleID = ?";
            cursor = db.rawQuery(query, new String[]{selectedDate, String.valueOf(cycleID)});

            if (cursor.moveToFirst()) {
                do {
                    int rentalSlotID = cursor.getInt(cursor.getColumnIndexOrThrow("CycleRentalSlotID"));
                    bookedRentalSlots.add(rentalSlotID);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return bookedRentalSlots;
    }










    public boolean addCycleRental(CycleRentalClass cycleRentalClass) {
        boolean addStatus = false;
        try {
            ContentValues values = new ContentValues();
            values.put("UserID", cycleRentalClass.getUserID());
            values.put("CycleID", cycleRentalClass.getCycleID());

            // Format the reserved date to "yyyy-MM-dd" before inserting
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String formattedDate = dateFormat.format(cycleRentalClass.getCycleReservedDate());
            values.put("CycleReservedDate", formattedDate);

            values.put("CycleRentalSlotID", cycleRentalClass.getCycleRentalSlotID());

            long rowId = database.insert("CycleRentals", null, values);
            if (rowId != -1) {
                addStatus = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return addStatus;
    }




















    public String getCycleNameForRentals(int cycleID){
        String cyclename="";
        try {
            Cursor cursor = database.rawQuery("Select * from Cycles where CycleID=" + cycleID, null);
            if (cursor.moveToFirst()) {
                cyclename = cursor.getString(1);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return cyclename;
    }

    public String getCyclePriceForRentals(int cycleID){
        String cycleprice="";
        try {
            Cursor cursor = database.rawQuery("Select * from Cycles where CycleID=" + cycleID, null);
            if (cursor.moveToFirst()) {
                cycleprice = cursor.getString(3);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return cycleprice;
    }

    public String getUserNameForRentals(int userID){
        String username="";
        try {
            Cursor cursor = database.rawQuery("Select * from RegisteredUsers where UserID=" + userID, null);
            if (cursor.moveToFirst()) {
                username = cursor.getString(2);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return username;
    }





























    public List<CycleRentalClass> getAllCycleRentals() {
        List<CycleRentalClass> cycleRentalClassList = new ArrayList<>();
        try {
            Cursor cursor = database.rawQuery("SELECT * FROM CycleRentals WHERE CycleReservingStatus = 'Booked'", null);
            if (cursor.moveToFirst()) {
                do {
                    CycleRentalClass cycleRentalClass = new CycleRentalClass();
                    cycleRentalClass.setCycleRentalID(cursor.getInt(0));
                    cycleRentalClass.setUserID(cursor.getInt(1));
                    cycleRentalClass.setCycleID(cursor.getInt(2));
                    cycleRentalClass.setCycleReservedDate(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(cursor.getString(3)));
                    cycleRentalClass.setCycleRentalPlacedDate(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(cursor.getString(4)));
                    cycleRentalClassList.add(cycleRentalClass);
                } while (cursor.moveToNext());
            }
        }catch (Exception c){
            c.printStackTrace();
        }
        return cycleRentalClassList;
    }





























    public List<CycleRentalClass> getAllCycleRentalsForUser(int userID) {
        List<CycleRentalClass> cycleRentalClassList = new ArrayList<>();
        try {
            Cursor cursor = database.rawQuery("SELECT * FROM CycleRentals WHERE CycleReservingStatus = 'Booked' AND UserID="+userID, null);
            if (cursor.moveToFirst()) {
                do {
                    CycleRentalClass cycleRentalClass = new CycleRentalClass();
                    cycleRentalClass.setCycleRentalID(cursor.getInt(0));
                    cycleRentalClass.setUserID(cursor.getInt(1));
                    cycleRentalClass.setCycleID(cursor.getInt(2));
                    cycleRentalClass.setCycleReservedDate(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(cursor.getString(3)));
                    cycleRentalClass.setCycleRentalPlacedDate(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(cursor.getString(4)));
                    cycleRentalClassList.add(cycleRentalClass);
                } while (cursor.moveToNext());
            }
        }catch (Exception c){
            c.printStackTrace();
        }
        return cycleRentalClassList;
    }





















    public UserClass getUserLogged(int userID) {
        UserClass userClass = new UserClass();
        try{
            Cursor cursor = database.rawQuery("Select * from RegisteredUsers where UserID="+userID,null);
            if(cursor.moveToFirst()){
                byte[] image_room = cursor.getBlob(1);
                if (image_room != (null) && image_room.length > 0) {
                    Bitmap user_image = BitmapFactory.decodeByteArray(image_room, 0, image_room.length);
                    userClass.setProfileImage(user_image);
                }
                userClass.setUserFullName(cursor.getString(2));
                userClass.setUserEmail(cursor.getString(3));
                userClass.setUserPassword(cursor.getString(4));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return userClass;
    }




















    public boolean isUserEmailDuplicate(int userID, String userEmail) {
        boolean isDuplicate = false;
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM RegisteredUsers WHERE UserEmail = ? AND UserID != ?";
            cursor = database.rawQuery(query, new String[]{userEmail, String.valueOf(userID)});
            if (cursor.moveToFirst()) {
                isDuplicate = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return isDuplicate;
    }

    public boolean updateUser(UserClass userClass, int userID) {
        boolean updatestatus = false;
        Bitmap imagetostorebitmap = userClass.getProfileImage();
        byteArrayOutputStream = new ByteArrayOutputStream();
        imagetostorebitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        convert_image_into_bytes = byteArrayOutputStream.toByteArray();
        try {
            ContentValues values = new ContentValues();
            values.put("UserFullName", userClass.getUserFullName());
            values.put("UserEmail",userClass.getUserEmail());
            values.put("UserPassword",userClass.getUserPassword());
            values.put("ProfilePicture",convert_image_into_bytes);
            long rowId = database.update("RegisteredUsers", values, "UserID=" +userID, null);
            if (rowId != -1) {
                updatestatus = true;
            }
        }catch (Exception c){
            c.printStackTrace();
        }
        return updatestatus;
    }
}