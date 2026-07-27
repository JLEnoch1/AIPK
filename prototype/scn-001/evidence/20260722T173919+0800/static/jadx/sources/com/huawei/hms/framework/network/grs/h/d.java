package com.huawei.hms.framework.network.grs.h;

import android.os.SystemClock;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, a> f12297a = new ConcurrentHashMap(16);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f12298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f12299b;

        public a(long j, long j2) {
            this.f12298a = j;
            this.f12299b = j2;
        }

        public boolean a() {
            return SystemClock.elapsedRealtime() - this.f12299b <= this.f12298a;
        }
    }

    public static a a(String str) {
        Logger.v("RequestUtil", "map size of get is before:" + f12297a.size());
        a aVar = f12297a.get(str);
        Logger.v("RequestUtil", "map size of get is after:" + f12297a.size());
        return aVar;
    }

    public static void a(String str, a aVar) {
        Logger.v("RequestUtil", "map size of put is before:" + f12297a.size());
        f12297a.put(str, aVar);
        Logger.v("RequestUtil", "map size of put is after:" + f12297a.size());
    }
}
