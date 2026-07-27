package com.baidu.mapapi.map;

import android.graphics.Point;
import android.util.Log;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* JADX INFO: loaded from: classes.dex */
public final class MapStatusUpdate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4754a = "MapStatusUpdate";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    MapStatus f4756c;
    LatLng d;
    LatLngBounds e;
    int f;
    int g;
    float h;
    int i;
    int j;
    float k;
    Point l;
    int m = 0;
    int n = 0;
    int o = 0;
    int p = 0;

    private MapStatusUpdate() {
    }

    MapStatus a(com.baidu.mapsdkplatform.comapi.map.b bVar, MapStatus mapStatus) {
        if (bVar == null || mapStatus == null) {
            return null;
        }
        switch (this.f4755b) {
            case 3:
                LatLngBounds latLngBounds = this.e;
                if (latLngBounds != null) {
                    GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
                    GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.e.northeast);
                    double longitudeE6 = geoPointLl2mc.getLongitudeE6();
                    double latitudeE6 = geoPointLl2mc2.getLatitudeE6();
                    double longitudeE62 = geoPointLl2mc2.getLongitudeE6();
                    int latitudeE62 = (int) geoPointLl2mc.getLatitudeE6();
                    WinRound winRound = mapStatus.f4750c.j;
                    float fA = bVar.a((int) longitudeE6, (int) latitudeE6, (int) longitudeE62, latitudeE62, winRound.right - winRound.left, winRound.bottom - winRound.top);
                    break;
                }
                break;
            case 5:
                GeoPoint geoPointA = bVar.a((bVar.D() / 2) + this.i, (bVar.q() / 2) + this.j);
                break;
            case 7:
                Point point = this.l;
                break;
            case 9:
                LatLngBounds latLngBounds2 = this.e;
                if (latLngBounds2 != null) {
                    GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLngBounds2.southwest);
                    GeoPoint geoPointLl2mc4 = CoordUtil.ll2mc(this.e.northeast);
                    float fA2 = bVar.a((int) geoPointLl2mc3.getLongitudeE6(), (int) geoPointLl2mc4.getLatitudeE6(), (int) geoPointLl2mc4.getLongitudeE6(), (int) geoPointLl2mc3.getLatitudeE6(), this.f, this.g);
                    break;
                }
                break;
            case 10:
                if (this.e != null) {
                    int iD = (bVar.D() - this.m) - this.o;
                    if (iD < 0) {
                        iD = bVar.D();
                        Log.e(f4754a, "Bound paddingLeft or paddingRight too larger, please check");
                    }
                    int iQ = (bVar.q() - this.n) - this.p;
                    if (iQ < 0) {
                        iQ = bVar.q();
                        Log.e(f4754a, "Bound paddingTop or paddingBottom too larger, please check");
                    }
                    float fA3 = a(this.e, bVar, iD, iQ);
                    LatLng latLngA = a(this.e, bVar, a(fA3));
                    if (latLngA != null) {
                        boolean zA = a(this.e, bVar);
                        boolean zA2 = a(this.m, this.n, this.o, this.p, bVar);
                        if (zA || zA2) {
                            MapStatus mapStatus2 = new MapStatus(mapStatus.rotate, latLngA, mapStatus.overlook, fA3, null, null);
                            bVar.a(a(mapStatus2));
                        } else if (bVar.r() != null) {
                        }
                    } else {
                        Log.e(f4754a, "Bound center error");
                    }
                    break;
                }
                break;
            case 11:
                if (this.e != null) {
                    int iD2 = (bVar.D() - this.m) - this.o;
                    if (iD2 < 0) {
                        iD2 = bVar.D();
                        Log.e(f4754a, "Bound paddingLeft or paddingRight too larger, please check");
                    }
                    int iQ2 = (bVar.q() - this.n) - this.p;
                    if (iQ2 < 0) {
                        iQ2 = bVar.q();
                        Log.e(f4754a, "Bound paddingTop or paddingBottom too larger, please check");
                    }
                    GeoPoint geoPointLl2mc5 = CoordUtil.ll2mc(this.e.southwest);
                    GeoPoint geoPointLl2mc6 = CoordUtil.ll2mc(this.e.northeast);
                    float fA4 = bVar.a((int) geoPointLl2mc5.getLongitudeE6(), (int) geoPointLl2mc6.getLatitudeE6(), (int) geoPointLl2mc6.getLongitudeE6(), (int) geoPointLl2mc5.getLatitudeE6(), iD2, iQ2);
                    Point point2 = new Point(this.m + (iD2 / 2), this.n + (iQ2 / 2));
                    break;
                }
                break;
        }
        return null;
    }

    MapStatusUpdate(int i) {
        this.f4755b = i;
    }

    private float a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.b bVar, int i, int i2) {
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.northeast);
        int longitudeE6 = (int) geoPointLl2mc.getLongitudeE6();
        int latitudeE6 = (int) geoPointLl2mc.getLatitudeE6();
        return bVar.a(longitudeE6, (int) geoPointLl2mc2.getLatitudeE6(), (int) geoPointLl2mc2.getLongitudeE6(), latitudeE6, i, i2);
    }

    private boolean a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.b bVar) {
        MapStatusUpdate mapStatusUpdateR = bVar.r();
        if (mapStatusUpdateR == null) {
            return true;
        }
        LatLng latLng = latLngBounds.southwest;
        double d = latLng.latitude;
        double d2 = latLng.longitude;
        LatLng latLng2 = latLngBounds.northeast;
        double d3 = latLng2.latitude;
        double d4 = latLng2.longitude;
        LatLngBounds latLngBounds2 = mapStatusUpdateR.e;
        LatLng latLng3 = latLngBounds2.southwest;
        double d5 = latLng3.latitude;
        double d6 = latLng3.longitude;
        LatLng latLng4 = latLngBounds2.northeast;
        return (d == d5 && d2 == d6 && d3 == latLng4.latitude && d4 == latLng4.longitude) ? false : true;
    }

    private boolean a(int i, int i2, int i3, int i4, com.baidu.mapsdkplatform.comapi.map.b bVar) {
        MapStatusUpdate mapStatusUpdateR = bVar.r();
        return (mapStatusUpdateR != null && i == mapStatusUpdateR.m && i2 == mapStatusUpdateR.n && i3 == mapStatusUpdateR.o && i4 == mapStatusUpdateR.p) ? false : true;
    }

    private LatLng a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.b bVar, float f) {
        double longitudeE6;
        double latitudeE6;
        double latitudeE62;
        if (latLngBounds == null || bVar == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.getCenter());
        int i = this.m;
        double d = i * f;
        int i2 = this.o;
        double d2 = i2 * f;
        double d3 = this.n * f;
        double d4 = this.p * f;
        if (i > i2) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() - ((d - d2) / 2.0d);
        } else if (i < i2) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() + ((d2 - d) / 2.0d);
        } else {
            longitudeE6 = geoPointLl2mc.getLongitudeE6();
        }
        int i3 = this.n;
        int i4 = this.p;
        if (i3 < i4) {
            latitudeE62 = geoPointLl2mc.getLatitudeE6() - ((d4 - d3) / 2.0d);
        } else if (i3 > i4) {
            latitudeE62 = geoPointLl2mc.getLatitudeE6();
            d3 -= d4;
        } else {
            latitudeE6 = geoPointLl2mc.getLatitudeE6();
            return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
        }
        latitudeE6 = latitudeE62 + (d3 / 2.0d);
        return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
    }

    private MapStatusUpdate a(MapStatus mapStatus) {
        MapStatusUpdate mapStatusUpdate = new MapStatusUpdate();
        synchronized (this) {
            mapStatusUpdate.f4756c = mapStatus;
            mapStatusUpdate.e = this.e;
            mapStatusUpdate.m = this.m;
            mapStatusUpdate.n = this.n;
            mapStatusUpdate.o = this.o;
            mapStatusUpdate.p = this.p;
        }
        return mapStatusUpdate;
    }

    private float a(float f) {
        return (float) (Math.pow(2.0d, 18.0f - f) / ((double) SysOSUtil.getDensityDpi()));
    }
}
