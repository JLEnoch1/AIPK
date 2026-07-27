package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.net.Uri;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f12254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.g.a f12256c;
    private int d;
    private Context e;
    private String f;
    private GrsBaseInfo g;
    private com.huawei.hms.framework.network.grs.e.c h;

    private enum a {
        GRSPOST,
        GRSGET,
        GRSDEFAULT
    }

    public b(String str, int i, com.huawei.hms.framework.network.grs.g.a aVar, Context context, String str2, GrsBaseInfo grsBaseInfo, com.huawei.hms.framework.network.grs.e.c cVar) {
        this.f12255b = str;
        this.f12256c = aVar;
        this.d = i;
        this.e = context;
        this.f = str2;
        this.g = grsBaseInfo;
        this.h = cVar;
    }

    private String a(String str) {
        return Uri.parse(str).getPath();
    }

    private a h() {
        if (this.f12255b.isEmpty()) {
            return a.GRSDEFAULT;
        }
        String strA = a(this.f12255b);
        return strA.contains("1.0") ? a.GRSGET : strA.contains("2.0") ? a.GRSPOST : a.GRSDEFAULT;
    }

    public com.huawei.hms.framework.network.grs.g.a a() {
        return this.f12256c;
    }

    public Context b() {
        return this.e;
    }

    public String c() {
        return this.f12255b;
    }

    public int d() {
        return this.d;
    }

    public String e() {
        return this.f;
    }

    public com.huawei.hms.framework.network.grs.e.c f() {
        return this.h;
    }

    public Callable<e> g() {
        if (a.GRSDEFAULT.equals(h())) {
            return null;
        }
        return a.GRSGET.equals(h()) ? new g(this.f12255b, this.d, this.f12256c, this.e, this.f, this.g) : new h(this.f12255b, this.d, this.f12256c, this.e, this.f, this.g, this.h);
    }
}
