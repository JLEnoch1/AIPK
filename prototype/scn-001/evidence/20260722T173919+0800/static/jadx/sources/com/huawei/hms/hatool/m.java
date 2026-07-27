package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f12366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f12367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f12368c;
    public k d;

    public m(String str) {
    }

    public k a() {
        return this.f12368c;
    }

    public k a(String str) {
        if (str.equals("oper")) {
            return c();
        }
        if (str.equals("maint")) {
            return b();
        }
        if (str.equals("diffprivacy")) {
            return a();
        }
        if (str.equals("preins")) {
            return d();
        }
        y.f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: " + str);
        return null;
    }

    public void a(k kVar) {
        this.f12366a = kVar;
    }

    public k b() {
        return this.f12366a;
    }

    public void b(k kVar) {
        this.f12367b = kVar;
    }

    public k c() {
        return this.f12367b;
    }

    public k d() {
        return this.d;
    }
}
