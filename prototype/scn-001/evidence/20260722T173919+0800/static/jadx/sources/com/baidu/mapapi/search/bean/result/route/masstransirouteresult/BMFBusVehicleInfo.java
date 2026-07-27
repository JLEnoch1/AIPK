package com.baidu.mapapi.search.bean.result.route.masstransirouteresult;

import com.baidu.mapapi.search.core.BusInfo;

/* JADX INFO: loaded from: classes.dex */
public class BMFBusVehicleInfo extends BMFMassBaseVehicleInfo {
    public String firstTime;
    public String lastTime;
    public int passStationNum;
    public int type;

    public BMFBusVehicleInfo(BusInfo busInfo) {
        super(busInfo);
        this.type = busInfo.getType();
        this.passStationNum = busInfo.getStopNum();
    }
}
