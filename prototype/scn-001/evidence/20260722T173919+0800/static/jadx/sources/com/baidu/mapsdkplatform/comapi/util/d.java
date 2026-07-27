package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.baidu.mapsdkplatform.comapi.Initializer;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5514c;
    private final String d;
    private final String e;
    private final String f;

    d(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null || !externalFilesDir.exists()) {
                this.f5513b = context.getFilesDir().getPath();
            } else {
                this.f5513b = externalFilesDir.getPath();
            }
        } else if (Initializer.isAgreePrivacyMode()) {
            this.f5513b = Environment.getExternalStorageDirectory().getAbsolutePath();
        } else {
            this.f5513b = context.getFilesDir().getAbsolutePath();
        }
        this.f5512a = false;
        this.f5514c = this.f5513b + File.separator + "BaiduMapSDKNew";
        this.d = context.getCacheDir().getAbsolutePath();
        this.e = "";
        this.f = "";
    }

    public String a() {
        return this.f5513b + File.separator + "BaiduMapSDKNew";
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.f5513b;
    }

    public String d() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !d.class.isInstance(obj)) {
            return false;
        }
        return this.f5513b.equals(((d) obj).f5513b);
    }
}
