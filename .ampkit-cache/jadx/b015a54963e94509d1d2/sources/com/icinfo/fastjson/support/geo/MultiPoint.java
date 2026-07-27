package com.icinfo.fastjson.support.geo;

import com.icinfo.fastjson.annotation.JSONType;

/* JADX INFO: loaded from: classes4.dex */
@JSONType(orders = {"type", "bbox", "coordinates"}, typeName = "MultiPoint")
public class MultiPoint extends Geometry {
    private double[][] coordinates;

    public MultiPoint() {
        super("MultiPoint");
    }

    public double[][] getCoordinates() {
        return this.coordinates;
    }

    public void setCoordinates(double[][] dArr) {
        this.coordinates = dArr;
    }
}
