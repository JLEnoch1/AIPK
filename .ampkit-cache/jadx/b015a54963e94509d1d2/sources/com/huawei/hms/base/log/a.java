package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f12206c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12207a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12208b;

    public void a(Context context, int i, String str) {
        this.f12207a = i;
        this.f12208b = str;
        f12206c.a(context, "HMSCore");
    }

    public void b(int i, String str, String str2, Throwable th) {
        if (a(i)) {
            c cVarA = a(i, str, str2, th);
            String str3 = cVarA.c() + cVarA.a();
            f12206c.a(str3, i, str, str2 + '\n' + Log.getStackTraceString(th));
        }
    }

    public boolean a(int i) {
        return i >= this.f12207a;
    }

    public void a(int i, String str, String str2) {
        if (a(i)) {
            c cVarA = a(i, str, str2, null);
            f12206c.a(cVarA.c() + cVarA.a(), i, str, str2);
        }
    }

    public void a(String str, String str2) {
        c cVarA = a(4, str, str2, null);
        f12206c.a(cVarA.c() + '\n' + cVarA.a(), 4, str, str2);
    }

    public final c a(int i, String str, String str2, Throwable th) {
        c cVar = new c(8, this.f12208b, i, str);
        cVar.a(str2);
        cVar.a(th);
        return cVar;
    }
}
