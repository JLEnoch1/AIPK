package com.baidu.mapapi.search.bean.result.weather;

import com.baidu.mapapi.search.weather.WeatherSearchAlerts;

/* JADX INFO: loaded from: classes.dex */
public class WeatherSearchAlertsBean {
    private String desc;
    private String level;
    private String title;
    private String type;

    public WeatherSearchAlertsBean(WeatherSearchAlerts weatherSearchAlerts) {
        if (weatherSearchAlerts == null) {
            return;
        }
        this.type = weatherSearchAlerts.getType();
        this.level = weatherSearchAlerts.getLevel();
        this.title = weatherSearchAlerts.getTitle();
        this.desc = weatherSearchAlerts.getDesc();
    }
}
