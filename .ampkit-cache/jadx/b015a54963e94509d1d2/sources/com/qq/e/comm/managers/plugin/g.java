package com.qq.e.comm.managers.plugin;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f17714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f17715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17716c;
    private int d;
    private String e;

    public g(File file, File file2) {
        this.f17714a = file;
        this.f17715b = file2;
    }

    private int a(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return i;
        }
    }

    String b() {
        return this.f17716c;
    }

    public String c() {
        return this.e;
    }

    boolean c(Context context, boolean z) {
        try {
            if (this.f17715b.exists() && this.f17714a.exists()) {
                String strB = h.b(this.f17715b);
                this.e = strB;
                if (TextUtils.isEmpty(strB)) {
                    return false;
                }
                String[] strArrSplit = this.e.split("#####");
                if (strArrSplit.length == 2) {
                    String str = strArrSplit[1];
                    int iA = a(strArrSplit[0], 0);
                    if (c.a().a(str, this.f17714a)) {
                        this.f17716c = str;
                        this.d = iA;
                        if (Build.VERSION.SDK_INT < 34 || context == null || context.getApplicationInfo() == null || context.getApplicationInfo().targetSdkVersion < 34 || !z) {
                            return true;
                        }
                        if (!this.f17714a.canWrite() && !this.f17714a.canExecute()) {
                            return this.f17714a.canRead();
                        }
                        return this.f17714a.setReadOnly();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    boolean d(File file, File file2, Context context) {
        if (file == null || file2 == null) {
            return false;
        }
        if (file.equals(this.f17714a) || h.a(this.f17714a, file, context, true)) {
            return file2.equals(this.f17715b) || h.a(this.f17715b, file2, context, false);
        }
        return false;
    }

    int e() {
        return this.d;
    }
}
