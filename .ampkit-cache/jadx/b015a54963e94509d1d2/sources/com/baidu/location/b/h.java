package com.baidu.location.b;

import android.location.Location;
import android.os.Bundle;
import com.baidu.location.h.a.b;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f4078b = "NULL";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4079a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f4080c = -1;
    private int d = -1;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final h f4081a = new h();
    }

    private int a(String str) {
        return d.a(str);
    }

    public static h a() {
        return a.f4081a;
    }

    private String b(Location location) {
        StringBuilder sb = new StringBuilder();
        sb.append(location.getAccuracy());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(com.baidu.location.f.d.f4300a);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        Bundle extras = location.getExtras();
        if (extras == null || !extras.containsKey("meanCn0")) {
            sb.append(-1);
        } else {
            sb.append(extras.get("meanCn0"));
        }
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        if (extras == null || !extras.containsKey("SourceType")) {
            sb.append(-1);
        } else {
            sb.append(extras.get("SourceType"));
        }
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(f4078b);
        return sb.toString();
    }

    private void d() {
        String strA = com.baidu.location.h.a.b.a().a(b.EnumC0076b.GPS_CHECKER_STATUS);
        if (strA != null && d.a(strA, c.a().bV) == 0) {
            this.f4079a = true;
        }
    }

    public int a(Location location) {
        if (location == null) {
            return -1;
        }
        this.f4080c = System.currentTimeMillis() / 1000;
        if (!b()) {
            d();
        }
        int iA = b() ? a(b(location)) : -1;
        this.d = iA;
        return iA;
    }

    public void a(ArrayList<ArrayList<Float>> arrayList) {
        String string;
        StringBuilder sb = new StringBuilder();
        if (arrayList.size() == 0) {
            string = "NULL";
        } else {
            boolean z = true;
            for (ArrayList<Float> arrayList2 : arrayList) {
                if (arrayList2.size() == 6) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(";");
                    }
                    sb.append(String.format("%.1f,", arrayList2.get(2)));
                    sb.append(String.format("%.0f", arrayList2.get(3)));
                }
            }
            string = sb.toString();
        }
        f4078b = string;
    }

    public boolean b() {
        return this.f4079a;
    }

    public void c() {
        d.b();
        this.f4079a = false;
        f4078b = "";
        this.f4080c = -1L;
        this.d = -1;
    }
}
