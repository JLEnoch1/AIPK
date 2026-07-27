package com.baidu.mapapi.search.bean.result.route.masstransirouteresult;

import com.baidu.mapapi.search.core.PlaneInfo;

/* JADX INFO: loaded from: classes.dex */
public class BMFPlaneVehicleInfo extends BMFMassBaseVehicleInfo {
    String airlines;
    String bookingUrl;
    double discount;
    double price;

    public BMFPlaneVehicleInfo(PlaneInfo planeInfo) {
        super(planeInfo);
        if (planeInfo == null) {
            return;
        }
        this.price = planeInfo.getPrice();
        this.discount = planeInfo.getDiscount();
        this.airlines = planeInfo.getAirlines();
        this.bookingUrl = planeInfo.getBooking();
    }
}
