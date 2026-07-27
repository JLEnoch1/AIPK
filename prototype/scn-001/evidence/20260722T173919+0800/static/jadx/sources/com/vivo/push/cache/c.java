package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.util.ContextDelegate;
import com.vivo.push.util.g;
import com.vivo.push.util.p;
import com.vivo.push.util.w;
import com.vivo.push.util.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Object f19043a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<T> f19044b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f19045c;
    private byte[] d;
    private byte[] e;

    protected c(Context context) {
        this.f19045c = ContextDelegate.getContext(context);
        w wVarB = w.b();
        wVarB.a(this.f19045c);
        this.d = wVarB.c();
        this.e = wVarB.d();
        c();
    }

    private String b() {
        return y.b(this.f19045c).a(a(), null);
    }

    private void d(String str) {
        y.b(this.f19045c).b(a(), str);
    }

    protected abstract String a();

    protected abstract List<T> a(String str);

    abstract String b(String str) throws Exception;

    public final void c() {
        synchronized (f19043a) {
            g.a(a());
            this.f19044b.clear();
            c(b());
        }
    }

    protected final byte[] e() {
        byte[] bArr = this.d;
        return (bArr == null || bArr.length <= 0) ? w.b().c() : bArr;
    }

    protected final byte[] f() {
        byte[] bArr = this.e;
        return (bArr == null || bArr.length <= 0) ? w.b().d() : bArr;
    }

    public final void d() {
        synchronized (f19043a) {
            this.f19044b.clear();
            d("");
            p.d("CacheSettings", "clear " + a() + " strApps");
        }
    }

    private void c(String str) {
        if (TextUtils.isEmpty(str)) {
            p.d("CacheSettings", "ClientManager init " + a() + " strApps empty.");
            return;
        }
        if (str.length() > 10000) {
            p.d("CacheSettings", "sync " + a() + " strApps lenght too large");
            d();
            return;
        }
        try {
            p.d("CacheSettings", "ClientManager init " + a() + " strApps : " + str);
            List<T> listA = a(b(str));
            if (listA != null) {
                this.f19044b.addAll(listA);
            }
        } catch (Exception e) {
            d();
            p.d("CacheSettings", p.a(e));
        }
    }
}
