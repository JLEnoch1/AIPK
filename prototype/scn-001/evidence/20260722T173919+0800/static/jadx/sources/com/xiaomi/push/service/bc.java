package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: loaded from: classes5.dex */
public class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static bc f19775a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f1066a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f1067a;

    private bc(Context context) {
        this.f1067a = context.getApplicationContext();
    }

    public static bc a(Context context) {
        if (f19775a == null) {
            f19775a = new bc(context);
        }
        return f19775a;
    }

    @SuppressLint({"NewApi"})
    public int a() {
        int i = this.f1066a;
        if (i != 0) {
            return i;
        }
        try {
            this.f1066a = Settings.Global.getInt(this.f1067a.getContentResolver(), "device_provisioned", 0);
        } catch (Exception unused) {
        }
        return this.f1066a;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Uri m746a() {
        return Settings.Global.getUriFor("device_provisioned");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m747a() {
        String str = com.xiaomi.push.ab.f246a;
        return str.contains("xmsf") || str.contains("xiaomi") || str.contains("miui");
    }
}
