package com.baidu.location.indoor;

import android.location.Location;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Location> f4510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Location f4512c = null;

    i(String str, Location[] locationArr) {
        if (locationArr == null || locationArr.length <= 0) {
            return;
        }
        a(locationArr);
        this.f4511b = str;
    }

    private void a(Location[] locationArr) {
        if (locationArr == null || locationArr.length <= 0) {
            return;
        }
        if (this.f4510a == null) {
            this.f4510a = new ArrayList();
        }
        double latitude = 0.0d;
        double longitude = 0.0d;
        for (int i = 0; i < locationArr.length; i++) {
            latitude += locationArr[i].getLatitude();
            longitude += locationArr[i].getLongitude();
            this.f4510a.add(locationArr[i]);
        }
        if (this.f4512c == null) {
            Location location = new Location("gps");
            this.f4512c = location;
            location.setLatitude(latitude / ((double) locationArr.length));
            this.f4512c.setLongitude(longitude / ((double) locationArr.length));
        }
    }

    public String a() {
        return this.f4511b;
    }
}
