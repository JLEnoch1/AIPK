package com.netease.nimlib.biz.e.j;

import android.text.TextUtils;
import com.umeng.analytics.pro.dv;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {"121"})
public class ae extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14652c;
    private long d;
    private String e;
    private String f;
    private int g;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        fVar.a(cVar);
        this.f14652c = cVar.c(1);
        String strC = cVar.c(2);
        this.d = TextUtils.isEmpty(strC) ? 0L : Long.parseLong(strC);
        this.e = cVar.c(3);
        this.f = cVar.c(4);
        this.g = cVar.d(5);
        return null;
    }

    public long b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public int e() {
        return this.g;
    }

    public String a() {
        return this.f14652c;
    }
}
