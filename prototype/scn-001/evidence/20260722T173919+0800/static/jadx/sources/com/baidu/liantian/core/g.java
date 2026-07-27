package com.baidu.liantian.core;

import android.content.IntentFilter;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3922c;
    public IntentFilter d;

    public g(String str, IntentFilter intentFilter, String str2, String str3) {
        this.f3920a = str;
        this.d = intentFilter;
        this.f3921b = str2;
        this.f3922c = str3;
    }

    public final boolean a(g gVar) {
        if (gVar != null) {
            try {
                if (!TextUtils.isEmpty(gVar.f3920a) && !TextUtils.isEmpty(gVar.f3921b) && !TextUtils.isEmpty(gVar.f3922c) && gVar.f3920a.equals(this.f3920a) && gVar.f3921b.equals(this.f3921b) && gVar.f3922c.equals(this.f3922c)) {
                    IntentFilter intentFilter = gVar.d;
                    if (intentFilter != null) {
                        IntentFilter intentFilter2 = this.d;
                        return intentFilter2 == null || intentFilter2 == intentFilter;
                    }
                    return true;
                }
                return false;
            } catch (Throwable unused) {
                com.baidu.liantian.g.e.a();
            }
        }
        return false;
    }

    public final String toString() {
        try {
            return "PluginloaderIntentFilter:" + this.f3920a + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.f3921b + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.f3922c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.d;
        } catch (Throwable unused) {
            return "";
        }
    }
}
