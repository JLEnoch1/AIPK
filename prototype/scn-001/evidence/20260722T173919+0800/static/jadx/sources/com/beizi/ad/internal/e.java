package com.beizi.ad.internal;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static HashSet<String> f6484a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6486c;
    private String j;
    private WeakReference<Context> n;
    private String o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f6485b = k.PREFETCH;
    private int d = 3;
    private boolean e = false;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private boolean k = false;
    private boolean l = false;
    private boolean m = false;

    public e(Context context, String str) {
        this.o = "";
        this.n = new WeakReference<>(context);
        this.o = str;
    }

    public void a(boolean z) {
        this.k = z;
    }

    public Context b() {
        if (this.n.get() != null) {
            return this.n.get();
        }
        return null;
    }

    public String c() {
        return this.f6486c;
    }

    public int d() {
        if (this.f6485b == k.BANNER) {
            return this.f;
        }
        return -1;
    }

    public int e() {
        if (this.f6485b == k.BANNER) {
            return this.g;
        }
        return -1;
    }

    public int f() {
        return this.h;
    }

    public int g() {
        return this.i;
    }

    public boolean h() {
        return this.e;
    }

    public k i() {
        return this.f6485b;
    }

    public boolean j() {
        return (com.beizi.ad.internal.h.o.a(h.a().d()) || com.beizi.ad.internal.h.o.a(this.f6486c)) ? false : true;
    }

    public String k() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = b().getResources().getConfiguration().orientation == 2 ? "h" : "v";
            this.j = str;
            if (!com.beizi.ad.internal.h.o.a(str)) {
                jSONObject.put("mOrientation", this.j);
            }
            if (this.f > 0 && this.g > 0) {
                jSONObject.put("size", this.f + "x" + this.g);
            }
            int iG = g();
            int iF = f();
            if (iG > 0 && iF > 0) {
                k kVar = this.f6485b;
                k kVar2 = k.INTERSTITIAL;
                if (!kVar.equals(kVar2) && (this.f < 0 || this.g < 0)) {
                    jSONObject.put("max_size", iF + "x" + iG);
                } else if (this.f6485b.equals(kVar2)) {
                    jSONObject.put("size", iF + "x" + iG);
                }
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public boolean l() {
        return this.m;
    }

    public String a() {
        return this.o;
    }

    public void c(int i) {
        this.h = i;
    }

    public void a(String str) {
        this.o = str;
    }

    public void b(String str) {
        this.f6486c = str;
    }

    public void c(boolean z) {
        this.m = z;
    }

    public void d(int i) {
        this.i = i;
    }

    public void a(int i) {
        this.f = i;
    }

    public void b(int i) {
        this.g = i;
    }

    public void a(k kVar) {
        this.f6485b = kVar;
    }

    public void b(boolean z) {
        this.e = z;
    }
}
