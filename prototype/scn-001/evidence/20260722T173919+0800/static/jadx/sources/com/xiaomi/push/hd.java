package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile hd f19561a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Context f612a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, he> f613a = new HashMap();

    private hd(Context context) {
        this.f612a = context;
    }

    public static hd a(Context context) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (f19561a == null) {
            synchronized (hd.class) {
                if (f19561a == null) {
                    f19561a = new hd(context);
                }
            }
        }
        return f19561a;
    }

    private boolean a(String str, String str2, String str3, String str4, long j, String str5) {
        hj hjVar = new hj();
        hjVar.d(str3);
        hjVar.c(str4);
        hjVar.a(j);
        hjVar.b(str5);
        hjVar.a(true);
        hjVar.a("push_sdk_channel");
        hjVar.e(str2);
        return a(hjVar, str);
    }

    he a() {
        he heVar = this.f613a.get("UPLOADER_PUSH_CHANNEL");
        if (heVar != null) {
            return heVar;
        }
        he heVar2 = this.f613a.get("UPLOADER_HTTP");
        if (heVar2 != null) {
            return heVar2;
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    Map<String, he> m509a() {
        return this.f613a;
    }

    public void a(he heVar, String str) {
        if (heVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m509a().put(str, heVar);
        }
    }

    public boolean a(hj hjVar, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        }
        if (com.xiaomi.push.service.bm.a(hjVar, false)) {
            return false;
        }
        if (TextUtils.isEmpty(hjVar.d())) {
            hjVar.f(com.xiaomi.push.service.bm.a());
        }
        hjVar.g(str);
        com.xiaomi.push.service.bn.a(this.f612a, hjVar);
        return true;
    }

    public boolean a(String str, String str2, long j, String str3) {
        return a(this.f612a.getPackageName(), this.f612a.getPackageName(), str, str2, j, str3);
    }
}
