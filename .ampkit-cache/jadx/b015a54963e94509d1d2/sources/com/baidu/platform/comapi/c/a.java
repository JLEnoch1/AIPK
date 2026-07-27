package com.baidu.platform.comapi.c;

import com.baidu.platform.comapi.logstatistics.LogStatistics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static JSONObject f5794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f5795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LogStatistics f5796c = null;

    public static a a() {
        if (f5795b == null) {
            f5795b = new a();
        }
        if (f5794a == null) {
            f5794a = new JSONObject();
        }
        return f5795b;
    }

    private void b() {
        f5794a = null;
        f5794a = new JSONObject();
    }

    public synchronized boolean a(String str) {
        boolean zA;
        if (this.f5796c == null) {
            this.f5796c = LogStatistics.getInstance();
        }
        if (this.f5796c != null) {
            JSONObject jSONObject = f5794a;
            if (jSONObject != null && jSONObject.length() > 0) {
                zA = this.f5796c.a(1100, 1, str, f5794a.toString());
            } else {
                zA = this.f5796c.a(1100, 1, str, (String) null);
            }
            b();
        } else {
            zA = false;
        }
        return zA;
    }
}
