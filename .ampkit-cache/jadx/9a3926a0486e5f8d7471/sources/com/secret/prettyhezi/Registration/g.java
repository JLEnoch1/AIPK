package com.secret.prettyhezi.Registration;

import android.os.Build;
import android.provider.Settings;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class g implements Serializable {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public String f7215x0;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public String f7216x2 = Settings.Secure.getString(g4.h.j().getContentResolver(), "android_id");

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public String f7217x3 = g4.h.m();

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    public String f7218x4 = Build.MANUFACTURER + "(" + Build.MODEL + ")";

    public g(String str) {
        this.f7215x0 = str;
    }
}
