package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class bk implements ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile bk f19788a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f1077a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f1078a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f1079a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f1081a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, a> f1080a = new ConcurrentHashMap<>();

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f19789a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f1082a;

        a(String str, long j) {
            this.f1082a = str;
            this.f19789a = j;
        }

        abstract void a(bk bkVar);

        @Override // java.lang.Runnable
        public void run() {
            if (bk.f19788a != null) {
                Context context = bk.f19788a.f1078a;
                if (com.xiaomi.push.bg.d(context)) {
                    if (System.currentTimeMillis() - bk.f19788a.f1079a.getLong(":ts-" + this.f1082a, 0L) > this.f19789a || com.xiaomi.push.af.a(context)) {
                        com.xiaomi.push.r.a(bk.f19788a.f1079a.edit().putLong(":ts-" + this.f1082a, System.currentTimeMillis()));
                        a(bk.f19788a);
                    }
                }
            }
        }
    }

    private bk(Context context) {
        this.f1078a = context.getApplicationContext();
        this.f1079a = context.getSharedPreferences("sync", 0);
    }

    public static bk a(Context context) {
        if (f19788a == null) {
            synchronized (bk.class) {
                if (f19788a == null) {
                    f19788a = new bk(context);
                }
            }
        }
        return f19788a;
    }

    public String a(String str, String str2) {
        return this.f1079a.getString(str + Constants.COLON_SEPARATOR + str2, "");
    }

    @Override // com.xiaomi.push.service.ai
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo757a() {
        if (this.f1081a) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f1077a < 3600000) {
            return;
        }
        this.f1077a = jCurrentTimeMillis;
        this.f1081a = true;
        com.xiaomi.push.ai.a(this.f1078a).a(new bl(this), (int) (Math.random() * 10.0d));
    }

    public void a(a aVar) {
        if (this.f1080a.putIfAbsent(aVar.f1082a, aVar) == null) {
            com.xiaomi.push.ai.a(this.f1078a).a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    public void a(String str, String str2, String str3) {
        com.xiaomi.push.r.a(f19788a.f1079a.edit().putString(str + Constants.COLON_SEPARATOR + str2, str3));
    }
}
