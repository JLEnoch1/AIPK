package com.baidu.mapapi.search.bean.result.route.masstransirouteresult;

import com.baidu.mapapi.search.core.TrainInfo;

/* JADX INFO: loaded from: classes.dex */
public class BMFTrainVehicleInfo extends BMFMassBaseVehicleInfo {
    String booking;
    double price;

    public BMFTrainVehicleInfo(TrainInfo trainInfo) {
        super(trainInfo);
        this.price = trainInfo.getPrice();
        this.booking = trainInfo.getBooking();
    }
}
