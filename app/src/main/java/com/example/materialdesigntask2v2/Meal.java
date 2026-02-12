package com.example.materialdesigntask2v2;

import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;

public class Meal implements Serializable {
    private String name;
    private double price;
    private int imageRes;
    private boolean isFavorite;
    private String description;
    private String time;

    // Constructor
    public Meal(String name, double price, int imageRes, String description, String time) {
        this.name = name;
        this.price = price;
        this.imageRes = imageRes;
        this.isFavorite = false;
        this.description = description;
        this.time = time;
    }

//    // Parcelable constructor
//    protected Meal(Parcel in) {
//        name = in.readString();
//        price = in.readDouble();
//        imageRes = in.readInt();
//        isFavorite = in.readByte() != 0;
//        description = in.readString();
//        time = in.readString();
//    }

//    public static final Creator<Meal> CREATOR = new Creator<Meal>() {
//        @Override
//        public Meal createFromParcel(Parcel in) {
//            return new Meal(in);
//        }
//
//        @Override
//        public Meal[] newArray(int size) {
//            return new Meal[size];
//        }
//    };

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getImageRes() {
        return imageRes;
    }

    public void setImageRes(int imageRes) {
        this.imageRes = imageRes;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
//
//    @Override
//    public int describeContents() {
//        return 0;
//    }

//    @Override
//    public void writeToParcel(Parcel dest, int flags) {
//        dest.writeString(name);
//        dest.writeDouble(price);
//        dest.writeInt(imageRes);
//        dest.writeByte((byte) (isFavorite ? 1 : 0));
//        dest.writeString(description);
//        dest.writeString(time);
//    }
}