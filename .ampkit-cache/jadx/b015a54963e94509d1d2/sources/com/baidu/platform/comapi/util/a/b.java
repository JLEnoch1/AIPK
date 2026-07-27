package com.baidu.platform.comapi.util.a;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.vi.VIContext;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6027c;
    private String d;
    private String e;
    private String f;
    private String g;

    public void a(Context context) {
        this.f6025a = context.getFilesDir().getAbsolutePath();
        String absolutePath = context.getCacheDir().getAbsolutePath();
        this.d = absolutePath;
        this.e = absolutePath;
        this.f6026b = Environment.getExternalStorageDirectory().getPath();
        this.f6027c = Environment.getExternalStorageDirectory().getPath();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            this.f = externalFilesDir.getAbsolutePath();
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            this.g = externalCacheDir.getAbsolutePath();
        }
    }

    public String b() {
        if (TextUtils.isEmpty(this.f)) {
            a(VIContext.getContext());
        }
        return this.f;
    }

    public String c() {
        if (TextUtils.isEmpty(this.d)) {
            a(VIContext.getContext());
        }
        return this.d;
    }

    public String d() {
        if (TextUtils.isEmpty(this.f6025a)) {
            a(VIContext.getContext());
        }
        return this.f6025a;
    }

    public String e() {
        if (TextUtils.isEmpty(this.f6026b)) {
            a(VIContext.getContext());
        }
        return this.f6026b;
    }

    public String a() {
        if (TextUtils.isEmpty(this.f6027c)) {
            a(VIContext.getContext());
        }
        return this.f6027c;
    }
}
