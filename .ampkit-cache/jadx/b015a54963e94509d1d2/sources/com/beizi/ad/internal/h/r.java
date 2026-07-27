package com.beizi.ad.internal.h;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapController;
import com.beizi.ad.model.BeiZiLocation;
import com.beizi.ad.model.f;
import com.beizi.fusion.model.EnvInfo;
import com.beizi.fusion.model.RequestInfo;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static r i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6642c;
    public long e;
    private EnvInfo j;
    private f.d f = f.d.NET_OTHER;
    private f.c g = f.c.ISP_OTHER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6640a = true;
    private int h = -1;
    public String d = "WGS84";

    private r() {
        RequestInfo requestInfo;
        Context contextE = com.beizi.fusion.c.b.a().e();
        if (contextE == null || (requestInfo = RequestInfo.getInstance(contextE)) == null) {
            return;
        }
        if (!requestInfo.isInit) {
            requestInfo.init();
        }
        this.j = requestInfo.getEnvInfo();
    }

    public static synchronized r a() {
        if (i == null) {
            synchronized (r.class) {
                if (i == null) {
                    i = new r();
                }
            }
        }
        return i;
    }

    private void e() {
        BeiZiLocation beiZiLocationB;
        if (com.beizi.ad.f.a() == null || (beiZiLocationB = com.beizi.ad.f.a().b()) == null) {
            return;
        }
        this.f6641b = beiZiLocationB.getLongitude();
        this.f6642c = beiZiLocationB.getLatitude();
        this.d = beiZiLocationB.getType();
        this.e = beiZiLocationB.getTime();
    }

    public f.d b() {
        f.d dVar = this.f;
        f.d dVar2 = f.d.NET_OTHER;
        if (dVar == dVar2) {
            EnvInfo envInfo = this.j;
            if (envInfo != null) {
                String net = envInfo.getNet();
                if ("1".equals(net)) {
                    this.f = f.d.NET_3G;
                } else if ("2".equals(net)) {
                    this.f = f.d.NET_4G;
                } else if ("3".equals(net)) {
                    this.f = f.d.NET_5G;
                } else if ("4".equals(net)) {
                    this.f = f.d.NET_WIFI;
                } else if ("5".equals(net)) {
                    this.f = dVar2;
                } else if (GlobalSetting.NATIVE_UNIFIED_AD.equals(net)) {
                    this.f = f.d.NET_2G;
                }
            } else {
                this.f = s.b(com.beizi.ad.internal.h.a().j);
            }
        }
        return this.f;
    }

    public f.c c() {
        f.c cVar = this.g;
        f.c cVar2 = f.c.ISP_OTHER;
        if (cVar == cVar2) {
            EnvInfo envInfo = this.j;
            if (envInfo != null) {
                String isp = envInfo.getIsp();
                if ("0".equals(isp)) {
                    this.g = f.c.ISP_UNKNOWN;
                } else if ("1".equals(isp)) {
                    this.g = f.c.ISP_CN_MOBILE;
                } else if ("2".equals(isp)) {
                    this.g = f.c.ISP_CN_UNICOM;
                } else if ("3".equals(isp)) {
                    this.g = f.c.ISP_CN_TEL;
                }
            } else if (cVar == cVar2) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) com.beizi.ad.internal.h.a().j.getSystemService("phone");
                    if (telephonyManager != null && 5 == telephonyManager.getSimState()) {
                        String simOperator = telephonyManager.getSimOperator();
                        if (simOperator == null) {
                            this.g = f.c.ISP_UNKNOWN;
                        } else if (simOperator.equals("46000") || simOperator.equals("46002") || simOperator.equals("46007")) {
                            this.g = f.c.ISP_CN_MOBILE;
                        } else if (simOperator.equals("46001")) {
                            this.g = f.c.ISP_CN_UNICOM;
                        } else if (simOperator.equals("46003")) {
                            this.g = f.c.ISP_CN_TEL;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return this.g;
    }

    @SuppressLint({"MissingPermission"})
    public void d() {
        try {
            if (TextUtils.isEmpty(this.f6641b) && TextUtils.isEmpty(this.f6642c)) {
                if (com.beizi.ad.f.a() != null && !com.beizi.ad.f.a().a()) {
                    e();
                    return;
                }
                Context contextE = com.beizi.ad.internal.h.a().e();
                if (contextE.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0 && contextE.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    e();
                    return;
                }
                LocationManager locationManager = (LocationManager) contextE.getSystemService(MapController.LOCATION_LAYER_TAG);
                if (locationManager == null) {
                    return;
                }
                Iterator<String> it = locationManager.getProviders(true).iterator();
                Location location = null;
                while (it.hasNext()) {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
                    if (lastKnownLocation != null && (location == null || (lastKnownLocation.getTime() > 0 && location.getTime() > 0 && lastKnownLocation.getTime() > location.getTime()))) {
                        location = lastKnownLocation;
                    }
                }
                if (location == null) {
                    e();
                    return;
                }
                this.f6641b = String.valueOf(location.getLongitude());
                this.f6642c = String.valueOf(location.getLatitude());
                this.e = location.getTime();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
