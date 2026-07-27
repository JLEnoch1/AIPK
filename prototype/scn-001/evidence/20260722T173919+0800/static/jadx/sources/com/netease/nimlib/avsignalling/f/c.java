package com.netease.nimlib.avsignalling.f;

import com.umeng.analytics.pro.ei;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {ei.m}, b = {"13#2"})
public class c extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<com.netease.nimlib.push.packet.b.c> f14292c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14292c = new ArrayList<>();
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            this.f14292c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        return null;
    }

    public ArrayList<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14292c;
    }
}
