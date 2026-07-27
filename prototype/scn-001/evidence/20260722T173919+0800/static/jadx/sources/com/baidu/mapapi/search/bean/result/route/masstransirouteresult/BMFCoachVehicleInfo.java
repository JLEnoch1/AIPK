package com.baidu.mapapi.search.bean.result.route.masstransirouteresult;

import com.baidu.mapapi.search.core.CoachInfo;

/* JADX INFO: loaded from: classes.dex */
public class BMFCoachVehicleInfo extends BMFMassBaseVehicleInfo {
    String bookingUrl;
    double price;
    String providerName;
    String providerUrl;

    public BMFCoachVehicleInfo(CoachInfo coachInfo) {
        super(coachInfo);
        if (coachInfo == null) {
            return;
        }
        this.price = coachInfo.getPrice();
        this.bookingUrl = coachInfo.getBooking();
        this.providerName = coachInfo.getProviderName();
        this.providerUrl = coachInfo.getProviderUrl();
    }
}
