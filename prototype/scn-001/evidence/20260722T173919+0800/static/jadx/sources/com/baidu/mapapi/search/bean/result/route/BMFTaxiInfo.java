package com.baidu.mapapi.search.bean.result.route;

import com.baidu.mapapi.search.core.TaxiInfo;

/* JADX INFO: loaded from: classes.dex */
public class BMFTaxiInfo {
    String desc;
    int distance;
    int duration;
    double perKMPrice;
    double startPrice;
    float totalPrice;

    public BMFTaxiInfo(TaxiInfo taxiInfo) {
        if (taxiInfo == null) {
            return;
        }
        this.desc = taxiInfo.getDesc();
        this.distance = taxiInfo.getDistance();
        this.duration = taxiInfo.getDuration();
        double perKMPrice = taxiInfo.getPerKMPrice();
        this.perKMPrice = perKMPrice;
        if (Double.isNaN(perKMPrice)) {
            this.perKMPrice = -1.0d;
        }
        double startPrice = taxiInfo.getStartPrice();
        this.startPrice = startPrice;
        if (Double.isNaN(startPrice)) {
            this.startPrice = -1.0d;
        }
        float totalPrice = taxiInfo.getTotalPrice();
        this.totalPrice = totalPrice;
        if (Float.isNaN(totalPrice)) {
            this.totalPrice = -1.0f;
        }
    }
}
