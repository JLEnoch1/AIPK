package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f12357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f12358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f12359c;
    public String d;

    public k1(Context context) {
        if (context != null) {
            this.f12359c = context.getApplicationContext();
        }
        this.f12357a = new k();
        this.f12358b = new k();
    }

    public k1 a(int i, String str) {
        k kVar;
        y.c("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + i);
        if (!t0.b(str)) {
            str = "";
        }
        if (i == 0) {
            kVar = this.f12357a;
        } else {
            if (i != 1) {
                y.f("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
                return this;
            }
            kVar = this.f12358b;
        }
        kVar.b(str);
        return this;
    }

    public k1 a(String str) {
        y.c("hmsSdk", "Builder.setAppID is execute");
        this.d = str;
        return this;
    }

    @Deprecated
    public k1 a(boolean z) {
        y.c("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
        this.f12357a.j().a(z);
        this.f12358b.j().a(z);
        return this;
    }

    public void a() {
        if (this.f12359c == null) {
            y.b("hmsSdk", "analyticsConf create(): context is null,create failed!");
            return;
        }
        y.c("hmsSdk", "Builder.create() is execute.");
        h1 h1Var = new h1("_hms_config_tag");
        h1Var.b(new k(this.f12357a));
        h1Var.a(new k(this.f12358b));
        f1.a().a(this.f12359c);
        g1.a().a(this.f12359c);
        m1.c().a(h1Var);
        f1.a().a(this.d);
    }

    @Deprecated
    public k1 b(boolean z) {
        y.c("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
        this.f12357a.j().b(z);
        this.f12358b.j().b(z);
        return this;
    }

    @Deprecated
    public k1 c(boolean z) {
        y.c("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
        this.f12357a.j().c(z);
        this.f12358b.j().c(z);
        return this;
    }
}
